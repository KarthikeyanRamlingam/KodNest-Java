
import java.io.FileWriter;
import java.io.IOException;

public class main3 {

    public static void main(String[] args) throws IOException {
        System.out.println("start");

        try (FileWriter fw = new FileWriter("C:\\Users\\acer\\OneDrive - ELCOT\\Desktop\\project\\KodNest-Java\\practice\\filehandle\\student.txt")) {
            fw.write("anu");
            fw.write(System.lineSeparator());
            fw.write("priya");
            fw.write(System.lineSeparator());
            fw.write("renu");
        } catch (Exception e) {
            e.printStackTrace();
        }
        System.out.println("end");
    }
}
