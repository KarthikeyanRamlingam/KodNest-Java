
import java.util.*;

public class Collection0112 {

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
        System.out.println("Binary search");

        int index = Collections.binarySearch(al, 50);
        System.out.println("index: " + index);
        int index2 = Collections.binarySearch(al, 90);
        System.out.println("index: " + index2);
        System.out.println("suffle");
        Collections.shuffle(al);
        System.out.println(al);
        System.out.println("swap");
        Collections.swap(al, 4, 1);
        System.out.println(al);
        System.out.println("Frequency");
        al.add(40);
        al.add(50);
        al.add(40);
        System.out.println(al);
        int count = Collections.frequency(al, 40);
        System.out.println("count: " + count);
    }
}
