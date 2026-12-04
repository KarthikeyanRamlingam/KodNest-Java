
interface student {

    void stud();
}

class stud1 implements student {

    @Override
    public void stud() {
        System.out.println("karthik");
    }
}

public class Main {

    public static void main(String[] args) {

        student st = new stud1();
        st.stud();
    }
}
