
import java.util.*;

class sortmethod implements Comparator<compare2> {

    @Override
    public int compare(compare2 obj1, compare2 obj2) {
        //return obj1.roll - obj2.roll;
        return obj2.roll - obj1.roll;
    }

}

public class compare2 {

    int roll;
    String name;
    int marks;

    compare2(int roll, String name, int marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }

    public static void main(String[] args) {
        compare2 s1 = new compare2(11, "kk", 89);
        compare2 s2 = new compare2(13, "renu", 95);
        compare2 s3 = new compare2(12, "sasi", 99);

        List al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);

        System.out.println(al);

        sortmethod sm = new sortmethod();

        Collections.sort(al, sm);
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
}
