
import java.util.*;

class Student {

    int roll;
    String name;

    Student(int roll, String name) {
        this.roll = roll;
        this.name = name;
    }

    void display() {
        System.out.println("Roll: " + roll + " " + "name: " + name);
    }

    @Override
    public boolean equals(Object obj) {
        Student s = (Student) obj;
        if (this.roll == s.roll && this.name == s.name) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public int hashCode()
    {
        return Objects.hash(roll,name);
    }
}

public class hashset {

    public static void main(String[] args) {
        Student s1 = new Student(11, "karthik");
        Student s2 = new Student(12, "Sheela");
        Student s3 = new Student(11, "karthik");

        System.out.println(s1.equals(s2));
        System.out.println(s1.equals(s3));

        HashSet hs = new HashSet();
        hs.add(s1);
        hs.add(s2);
        hs.add(s3);
        System.out.println(hs);
    }
}
