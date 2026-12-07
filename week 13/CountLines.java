import java.io.*;

public class CountLines {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new FileReader("sample.txt"));
        int lines = 0;
        while (br.readLine() != null) {
            lines++;
        }
        br.close();
        System.out.println("Lines: " + lines);
    }
}