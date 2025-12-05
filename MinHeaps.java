class MinHeap {
    int[] heap;
    int size;
    MinHeap(int capacity) {
        heap = new int[capacity];
        size = 0;
    }
    int parent(int i) 
    {
        return (i - 1) / 2;
    }
    int left(int i) 
    {
        return 2 * i + 1;
    }
    int right(int i) 
    {
        return 2 * i + 2;
    }

    void insert(int val) 
    {
        heap[size] = val;
        int i = size;
        size++;
        while (i > 0 && heap[i] < heap[parent(i)])
        {
            int temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;

            i = parent(i);
        }
    }

    int extractmin() 
    {
        int root = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapify(0);
        return root;
    }

    void heapify(int i) 
    {
        int smallest = i;
        int l = left(i);
        int r = right(i);

        if (l < size && heap[l] < heap[smallest])
            smallest = l;

        if (r < size && heap[r] < heap[smallest])
            smallest = r;

        if (smallest != i) 
        {
            int temp = heap[i];
            heap[i] = heap[smallest];
            heap[smallest] = temp;

            heapify(smallest);
        }
    }

    // Print heap
    void printHeap() 
    {
        if (size == 0) 
        {
            System.out.println("Heap is empty");
            return;
        }

        for (int i = 0; i < size; i++) 
        {
            System.out.print(heap[i] + " ");
        }
        System.out.println();
    }
}

public class MinHeaps 
{
    public static void main(String[] args) 
    {
        MinHeap h = new MinHeap(10);

        h.insert(40);
        h.insert(10);
        h.insert(30);
        h.insert(83);
        h.insert(23);
        h.insert(50);
        h.insert(5);

        h.printHeap();
        System.out.println("Extracted Min = " + h.extractmin());

    }
}
