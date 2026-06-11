import java.io.*;

public class TestBufferReader2 {
    public static void main(String[] args) {
        try {
            FileInputStream in = new FileInputStream("file.txt");
            BufferedReader br = new BufferedReader(new InputStreamReader(in));
            String s = null;
            while ((s = br.readLine()) != null) {
                System.out.println(s);
            }
            br.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}