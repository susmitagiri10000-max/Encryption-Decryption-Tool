import crypto.Aesgcmcipher;


public class Testaes {


    public static void main(String[] args)
            throws Exception {


        String msg = "Hello Encryption";


        String password = "MySecret123";


        String encrypted =
                Aesgcmcipher.encrypt(
                        msg,
                        password
                );


        System.out.println(
                "Encrypted: "
                + encrypted
        );



        String decrypted =
                Aesgcmcipher.decrypt(
                        encrypted,
                        password
                );


        System.out.println(
                "Decrypted: "
                + decrypted
        );

    }
}