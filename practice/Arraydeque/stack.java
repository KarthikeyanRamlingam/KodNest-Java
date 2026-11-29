
import java.util.*;

public class stack {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayDeque st = new ArrayDeque();

        for (int i = 0; i < 5; i++) {
            st.push(sc.next());
        }

        while (!st.isEmpty()) {
            System.out.println(st.pop());
        }
    }
}
