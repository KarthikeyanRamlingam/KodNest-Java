
import java.util.*;

public class stream {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);

        System.out.println(al);

        //stream
        al.stream()
                .filter(mark -> mark > 20)
                .forEach(mark -> System.out.println(mark));

        al.stream()
                .map(mark -> mark + 5)
                .forEach(mark -> System.out.println(mark));
    }
}
