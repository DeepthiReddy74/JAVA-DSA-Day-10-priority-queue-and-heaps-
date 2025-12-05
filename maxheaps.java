import java.util.*;
class maxheap {
    int[] heap;
    int size;
    maxheap(int capacity) {
        heap = new int[capacity];
        size = 0;
    }
    int parent(int i) {
        return (i - 1) / 2;
    }
    int left(int i) {
        return 2 * i + 1;
    }
    int right(int i) {
        return 2 * i + 2;
    }
    void insert(int val) {
        heap[size] = val;
        int i = size;
        size++;
        while (i > 0 && heap[i] > heap[parent(i)]) {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;
            i = parent(i);
        }
    }
    void printHeap() {
        System.out.print("Heap elements: ");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
    int extractmax() {
        if (size == 0) {
            System.out.println("Heap is empty");
            return -1;
        }
        int root = heap[0];   
        heap[0] = heap[size - 1];
        size--;
        heapify(0);
        return root;
    }
    void heapify(int i) {
        int largest = i;
        int l = left(i);
        int r = right(i);
        if (l < size && heap[l] > heap[largest])
            largest = l;
        if (r < size && heap[r] > heap[largest])
            largest = r;
        if (largest != i) {
            int temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;

            heapify(largest);
        }
    }
}
public class maxheaps {
    public static void main(String[] args) {
        maxheap a = new maxheap(10);
        a.insert(2);
        a.insert(6);
        a.insert(22);
        a.insert(8);
        a.insert(98);
        a.insert(7);
        a.insert(4);
        System.out.println("Before extractmax:");
        a.printHeap();
        System.out.println("Extracted max = " + a.extractmax());
        System.out.println("After extractmax:");
        a.printHeap();
    }
}
