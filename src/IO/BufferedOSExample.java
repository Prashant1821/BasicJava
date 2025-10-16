package IO;

import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

public class BufferedOSExample {
    public static void main(String[] args) throws IOException {
        OutputStream outputStream=new BufferedOutputStream(new FileOutputStream("File3.txt",true));//will create a new file if doesnt exist
        String message="From Buffered Stream!!!";
        outputStream.write(message.getBytes());
        outputStream.flush();
        outputStream.close();
    }
}
