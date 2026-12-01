
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class comparable implements Comparable<comparable> {

    int roll;
    String name;
    int marks;

    comparable(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }

    public static void main(String[] args) {
        comparable s1 = new comparable(11, "kk", 89);
        comparable s2 = new comparable(13, "renu", 95);
        comparable s3 = new comparable(12, "sasi", 99);

        List al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);

        

        System.out.println(al);

        Collections.sort(al);
        System.out.println(al);

    }

    // @Override
    // public int compareTo(comparable o) {
    //     if (this.roll > o.roll) {
    //         return 1;
    //     } else if (this.roll < o.roll) {
    //         return -1;
    //     } else {
    //         return 0;
    //     }
    // }
    // @Override
    // public int compareTo(comparable o) {
    //     return this.roll - o.roll;
    // }
    @Override
    public int compareTo(comparable o) {
        return o.roll - this.roll;
    }
}
