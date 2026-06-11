import java.io.*;

public class FileCopy{
    public static void main(String[] args) {
        try (FileInputStream fis = new FileInputStream("file.txt");
            FileOutputStream fos = new FileOutputStream("copyfile.txt")){
            
            byte[] buffer = new byte[1024];
            int length;
            while ((length = fis.read(buffer))!=-1){
                fos.write(buffer, 0, length);
            }
            System.out.println("文件复制完成");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}