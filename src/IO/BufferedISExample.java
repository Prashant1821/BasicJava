package IO;

import java.io.BufferedInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;

public class BufferedISExample  {
    public static void main(String[] args) throws IOException {
        InputStream stream=new BufferedInputStream(new FileInputStream("File1.txt"));
        int i;
        while ((i=stream.read())!=-1){
            System.out.print((char)i);
        }

        stream.close();
    }
}
