package crypto;

import javax.crypto.Cipher;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

public class Aesgcmcipher {


    private static final String ALGORITHM = "AES/GCM/NoPadding";


    private static SecretKeySpec getKey(String password) throws Exception {

        MessageDigest sha = MessageDigest.getInstance("SHA-256");

        byte[] key = sha.digest(
                password.getBytes(StandardCharsets.UTF_8)
        );

        return new SecretKeySpec(key, "AES");
    }



    public static String encrypt(
            String plainText,
            String password
    ) throws Exception {


        byte[] iv = new byte[12];

        SecureRandom random = new SecureRandom();
        random.nextBytes(iv);


        Cipher cipher = Cipher.getInstance(ALGORITHM);


        cipher.init(
                Cipher.ENCRYPT_MODE,
                getKey(password),
                new GCMParameterSpec(128, iv)
        );


        byte[] encrypted =
                cipher.doFinal(
                        plainText.getBytes(StandardCharsets.UTF_8)
                );


        byte[] combined = new byte[iv.length + encrypted.length];


        System.arraycopy(
                iv,
                0,
                combined,
                0,
                iv.length
        );


        System.arraycopy(
                encrypted,
                0,
                combined,
                iv.length,
                encrypted.length
        );


        return Base64.getEncoder()
                .encodeToString(combined);

    }



    public static String decrypt(
            String encryptedText,
            String password
    ) throws Exception {


        byte[] combined =
                Base64.getDecoder()
                .decode(encryptedText);


        byte[] iv = new byte[12];


        byte[] encrypted = new byte[combined.length - 12];


        System.arraycopy(
                combined,
                0,
                iv,
                0,
                12
        );


        System.arraycopy(
                combined,
                12,
                encrypted,
                0,
                encrypted.length
        );


        Cipher cipher = Cipher.getInstance(ALGORITHM);


        cipher.init(
                Cipher.DECRYPT_MODE,
                getKey(password),
                new GCMParameterSpec(128, iv)
        );


        byte[] decrypted =
                cipher.doFinal(encrypted);



        return new String(
                decrypted,
                StandardCharsets.UTF_8
        );

    }

}