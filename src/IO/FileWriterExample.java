package IO;

import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;

public class FileWriterExample {
    public static void main(String[] args) throws IOException {
        Writer writer=new FileWriter("File4.txt");
        String message="Hi There";
        writer.write(message);
        writer.flush();
        writer.close();
    }
}
