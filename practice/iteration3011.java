
import java.util.*;

public class iteration3011 {

    public static void main(String[] args) {
        List al = new ArrayList();

        al.add(10);
        al.add(20);
        al.add(30);
        al.add(40);
        al.add(50);
        al.add(60);
        al.add(70);
        System.out.println(al);
        System.out.println("forward");
        //iteration
        ListIterator lit = al.listIterator();
        while (lit.hasNext()) {
            System.out.print(lit.next() + " ");
        }
        System.out.println();

        System.out.println("backward");

        while (lit.hasPrevious()) {
            System.out.print(lit.previous() + " ");
        }
    }
}
