import java.io.*;

public class CountCharacters {
    public static void main(String[] args) throws IOException {
        FileReader fr = new FileReader("sample.txt");
        int count = 0;
        while (fr.read() != -1) {
            count++;
        }
        fr.close();
        System.out.println("Characters: " + count);
    }
}