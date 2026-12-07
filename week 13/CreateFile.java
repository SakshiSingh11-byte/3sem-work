import java.io.*;

public class CreateFile {
    public static void main(String[] args) throws IOException {
        File f = new File("sample.txt");
        f.createNewFile();
        System.out.println("File created");
    }
}