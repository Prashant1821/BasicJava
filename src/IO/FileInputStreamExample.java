package IO;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class FileInputStreamExample {
    public static void main(String[] args) throws IOException {
        InputStream inputStream=new FileInputStream("File1.txt");//It'll throw: java.io.FileNotFoundException if file not present
        System.out.println(inputStream);
        //int data = inputStream.read();

        //The read() method of an InputStream returns an int which contains
        // the byte value of the byte read. It reads 1 byte data at a time.
        // If no byte/data available in stream then it returns -1 and it tells us about end of stream

        //System.out.println("Data:"+data);
        //System.out.println("Data:"+(char)data);
        int d;
        while((d=inputStream.read())!=-1){
            System.out.print((char)d);
        }

        inputStream.close();



    }
}
