import java.util.*;
public class PriorityQueues { 
    public static void main(String[] args) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(); 
        int[] arr = {40, 10, 50, 20, 60, 30};
        System.out.println("Inserting elements into Priority Queue:");
        for (int x : arr) {
            pq.add(x);  // Insert element
        }
        System.out.println("priority queue: " + pq);
        System.out.println("Removed: " + pq.poll());
        System.out.println("queue after removing:"+pq);
    }
}
