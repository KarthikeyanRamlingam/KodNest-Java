
import java.util.LinkedHashMap;

public class linkHm {

    public static void main(String[] args) {

        LinkedHashMap<Integer, String> lhm = new LinkedHashMap<>();

        lhm.put(1, "ram");
        lhm.put(3, "ravi");
        lhm.put(2, "ragu");

        System.out.println(lhm);//itertion order

    }
}
