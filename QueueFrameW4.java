import java.util.*;
public class QueueFrameW4 {
    public static void main(String[] args) {
        // Quewue q = new Queue(5);
        Queue<Integer> q = new LinkedList<>();   // ArrayDeque <>();
        q.add(1);
        q.add(2);
        q.add(3);

        while(!q.isEmpty()) {
            System.out.println(q.peek());
            q.remove();
        }
    }
}
