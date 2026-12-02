
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

class Student {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

public class StudentMain {

    public static void main(String[] args) {

        Student s1 = new Student(11, "Anu", 89);
        Student s2 = new Student(12, "Banu", 99);
        Student s3 = new Student(11, "cinnu", 92);

        HashMap hm = new HashMap();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);

        System.out.println(hm);

        System.out.println("Key............");

        Set res1 = hm.keySet();
        Iterator it1 = res1.iterator();

        while (it1.hasNext()) {
            System.out.println(it1.next());
        }

        System.out.println("values..........");

        Collection res2 = hm.entrySet();

        Iterator it2 = res2.iterator();

        while (it2.hasNext()) {
            System.out.println(it2.next());
        }

    }
}
