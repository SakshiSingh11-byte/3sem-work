import java.io.*;

public class WriteFile {
    public static void main(String[] args) throws IOException {
        FileWriter fw = new FileWriter("sample.txt");
        fw.write("Hello\nWelcome to Java\nFile handling");
        fw.close();
        System.out.println("Written to file");
    }
}