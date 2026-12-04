
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class main1 {

    public static void main(String[] args) {
        String path1 = "C:\\Users\\acer\\OneDrive - ELCOT\\Desktop\\project\\KodNest-Java\\practice\\filehandle\\input1.txt";
        String path2 = "C:\\Users\\acer\\OneDrive - ELCOT\\Desktop\\project\\KodNest-Java\\practice\\filehandle\\output1.txt";

        FileReader fr = null;
        FileWriter fw = null;

        System.out.println("start");
        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            int data;
            while ((data = fr.read()) != -1) {
                fw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (fr != null) try {
                fr.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            if (fw != null) try {
                fw.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        System.out.println("DOne");
    }
}
