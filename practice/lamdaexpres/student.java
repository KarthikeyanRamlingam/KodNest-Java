
@FunctionalInterface
interface stud {

    abstract void displ(int a, int b);
}

public class student {

    public static void main(String[] args) {

        stud st = (a, b) -> System.out.println("add: " + (a + b));

        st.displ(10, 20);
    }
}
