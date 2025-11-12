package hpq;

public class Main {
    public static void main(String[] args) {
        MyHeapPriorityQueue q = new MyHeapPriorityQueue(10);

        q.add(4);
        q.add(0);
        q.add(20);
        q.add(6);
        q.add(7);
        q.add(9);
        q.add(10);

        while (!q.isEmpty()) {
            System.out.println(q.remove());
        }
    }
}
