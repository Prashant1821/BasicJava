package IO;

import java.io.File;
import java.io.IOException;

public class FileExample {
    public static void main(String[] args) throws IOException {
        File file=new File("File3.txt");//here we are not creating a file but only reference of file.
        // FIle wont be created from this method
        System.out.println(file.exists());//if file exists it'll give true
        if (!file.exists()){
            file.createNewFile();
        }
        System.out.println(file.exists());

        //If i want to make directory
        File file2=new File("Directory");
        if (!file2.exists()){
            file2.mkdir();
        }

    }
}
