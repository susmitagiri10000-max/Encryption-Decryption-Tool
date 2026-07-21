package service;

import crypto.Aesgcmcipher;

import java.io.File;
import java.nio.file.Files;



public class FileEncryptionService {


    // Encrypt File
    public void encryptFile(
            File inputFile,
            File outputFile,
            String password
    ) throws Exception {


        // Read original file bytes
        byte[] fileBytes = Files.readAllBytes(
                inputFile.toPath()
        );


        // Convert bytes to Base64 text
        String fileData = java.util.Base64
                .getEncoder()
                .encodeToString(fileBytes);



        // Encrypt using AES-GCM
        String encryptedData =
                Aesgcmcipher.encrypt(
                        fileData,
                        password
                );



        // Save encrypted data
        Files.writeString(
                outputFile.toPath(),
                encryptedData
        );

    }





    // Decrypt File
    public void decryptFile(
            File encryptedFile,
            File outputFile,
            String password
    ) throws Exception {



        // Read encrypted text
        String encryptedData =
                Files.readString(
                        encryptedFile.toPath()
                );



        // Decrypt AES-GCM
        String decryptedData =
                Aesgcmcipher.decrypt(
                        encryptedData,
                        password
                );



        // Convert Base64 back to bytes
        byte[] fileBytes =
                java.util.Base64
                .getDecoder()
                .decode(decryptedData);



        // Write original file
        Files.write(
                outputFile.toPath(),
                fileBytes
        );

    }

}