
import java.util.*;

public class Main {

    public static void main(String[] args) {

        ArrayDeque ad = new ArrayDeque();

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            ad.add(sc.nextInt());
        }
        System.out.println(ad.add(99));
        System.out.println(ad);
        System.out.println(ad.remove());
        System.out.println(ad);
        System.out.println(ad.remove());
        System.out.println(ad.peek());
        System.out.println(ad.poll());
        System.out.println(ad.offer(10));
        System.out.println(ad);

    }
}
