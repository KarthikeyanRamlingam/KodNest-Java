
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class main {

    public static void main(String[] args) throws IOException {

        String path1 = "C:\\Users\\acer\\OneDrive - ELCOT\\Desktop\\project\\KodNest-Java\\practice\\filehandle\\input.txt";
        String path2 = "C:\\Users\\acer\\OneDrive - ELCOT\\Desktop\\project\\KodNest-Java\\practice\\filehandle\\output.txt";

        FileInputStream fis = new FileInputStream(path1);
        FileOutputStream fos = new FileOutputStream(path2);

        int data;
        while ((data = fis.read()) != -1) {
            fos.write(data);
        }
        fis.close();
        fos.close();
        System.out.println("done");

    }
}
