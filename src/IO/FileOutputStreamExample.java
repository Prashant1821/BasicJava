package IO;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class FileOutputStreamExample {
    public static void main(String[] args) throws IOException {
        OutputStream outputStream=new FileOutputStream("File2.txt",true);//Will create a new file if file dont exist
        String message=" Writing in the file a/b";
        outputStream.write(message.getBytes());

        //The write(byte) method is used to write a single byte to the Java OutputStream.
        // The write() method of an OutputStream takes an int which contains the byte value of the byte to write.
        // Only the first byte of the int value is written. The rest is ignored.
        //write() method convert the data passed to binary format
        outputStream.flush();
        System.out.println("Successfully written");
        outputStream.close();
    }
}
