
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class main2 {

    public static void main(String[] args) {
        String path1 = "C:\\Users\\acer\\OneDrive - ELCOT\\Desktop\\project\\KodNest-Java\\practice\\filehandle\\inp2.txt";
        String path2 = "C:\\Users\\acer\\OneDrive - ELCOT\\Desktop\\project\\KodNest-Java\\practice\\filehandle\\out2.txt";

        FileReader fr = null;
        FileWriter fw = null;

        BufferedReader br = null;
        BufferedWriter bw = null;

        System.out.println("Buffer start");
        try {
            fr = new FileReader(path1);
            fw = new FileWriter(path2);

            br = new BufferedReader(fr);
            bw = new BufferedWriter(fw);

            String data;
            while ((data = br.readLine()) != null) {
                bw.write(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            if (br != null) try {
                br.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
            if (bw != null) try {
                bw.close();
            } catch (IOException ex) {
                ex.printStackTrace();
            }
        }
        System.out.println("Buffer Done");
    }
}
