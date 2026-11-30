
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Collection {

    public static void main(String[] args) {

        List l = new ArrayList();
        l.add(1);
        l.add(5);
        l.add(3);
        l.add(10);
        l.add(7);
        System.out.println(l);
        Collections.sort(l);

        System.out.println(Collections.max(l));
        System.out.println(Collections.min(l));

        ArrayList l2 = new ArrayList();

        l2.add("karthik");
        l2.add("renu");
        l2.add("sasi");
        l2.add("sheela");
        l2.add("priya");
        l2.add("abi");

        System.out.println(l2);

        Collections.sort(l2);

        System.out.println(l2);
    }
}
