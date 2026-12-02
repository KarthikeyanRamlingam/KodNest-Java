
import com.sun.source.tree.Tree;
import java.util.*;

public class treehm {

    public static void main(String[] args) {
        TreeMap<Integer, String> tm = new TreeMap<>();

        tm.put(1, "ram");
        tm.put(3, "ravi");
        tm.put(2, "ragu");
        System.out.println("adv forr loop");
        for (Map.Entry<Integer, String> x : tm.entrySet()) {
            System.out.println(x.getKey() + ":" + x.getValue());
        }
    }
}
