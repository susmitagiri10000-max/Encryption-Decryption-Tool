package service;

import crypto.Aesgcmcipher;


public class TextEncryptionService {


    public String encrypt(
            String plainText,
            String password
    ) throws Exception {


        return Aesgcmcipher.encrypt(
                plainText,
                password
        );

    }



    public String decrypt(
            String encryptedText,
            String password
    ) throws Exception {


        return Aesgcmcipher.decrypt(
                encryptedText,
                password
        );

    }

}