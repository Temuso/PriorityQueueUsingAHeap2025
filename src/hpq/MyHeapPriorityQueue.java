package hpq;

public class MyHeapPriorityQueue {
    private int[] data;
    private int n;

    public MyHeapPriorityQueue(int size) {
        data = new int[size];
        n = 0;
    }

    public boolean isEmpty() {
        return n == 0;
    }

    public boolean isFull() {
        return n == data.length;
    }

    public int peek() {
        return data[0];
    }

    public void add(int value) {
        if (isEmpty()) {
            data[n] = value;
            n++;
        } else {
            data[n] = value;
            siftUp(n);
            n++;
        }
    }

    public void siftUp(int k) {
        while (k > 0 && data[k] > data[parent(k)]) {
            // swap(data[k], data[parent(k)]);
            int temp = data[k];
            data[k] = data[parent(k)];
            data[parent(k)] = temp;
            k = parent(k);                  // this was missing!
        }
    }

    public int parent(int k) {
        return (k - 1) / 2;
    }

    // revised
    public int remove() {
        int value = data[0];
        // swap(data[0], data[n-1]);
        int temp = data[0];
        data[0] = data[n-1];
        data[n-1] = temp;
        n--;
        siftDown(0);
        return value;
    }

    // incomplete
    public void siftDown(int i) {
        int j = 2 * i + 1;          // point j at the left child
        while (j < n) {                // is there a left child?
            if (j + 1 < n) {        // is there a right child?
                if (data[j + 1] > data[j]) {
                    j = j + 1;
                }
            }
            if (data[j] > data[i]) {
                int temp = data[i];
                data[i] = data[j];
                data[j] = temp;
            } else {
                return; // it's already a heap
            }
            i = j;
            j = 2 * i + 1;
        }
    }


}
