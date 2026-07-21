package utility;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


public class FileUtility {


    // Read file data
    public static byte[] readFile(File file)
            throws IOException {


        FileInputStream fis =
                new FileInputStream(file);


        byte[] data =
                new byte[(int) file.length()];


        fis.read(data);


        fis.close();


        return data;

    }




    // Write data into file
    public static void writeFile(File file, byte[] data)
            throws IOException {


        FileOutputStream fos =
                new FileOutputStream(file);


        fos.write(data);


        fos.close();

    }




    // Create file if not exist
    public static void createFile(File file)
            throws IOException {


        if(!file.exists()){

            file.createNewFile();

        }

    }



}