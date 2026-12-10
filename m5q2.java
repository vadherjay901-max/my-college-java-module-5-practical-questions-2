
import java.io.FileInputStream;
import java.io.IOException;

public class m5q2 {
    public static void main(String[] args) {
        try {
            FileInputStream fin = new FileInputStream("demo.txt");

            int i;

            System.out.println("File Content:");

            while ((i = fin.read()) != -1) {
                System.out.print((char) i);
            }

            fin.close();
        }
        catch (IOException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
