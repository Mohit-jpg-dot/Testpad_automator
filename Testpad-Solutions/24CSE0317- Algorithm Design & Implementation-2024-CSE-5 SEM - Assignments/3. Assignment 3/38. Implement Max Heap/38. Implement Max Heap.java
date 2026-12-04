class MaxHeap {
    private java.util.ArrayList<Integer> heap;
    public MaxHeap() {
        heap = new java.util.ArrayList<>();
    }
    public void insert(int val) {
        heap.add(val);
        int currentIndex = heap.size() - 1;
        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            if (heap.get(currentIndex) > heap.get(parentIndex)) {
                int temp = heap.get(currentIndex);
                heap.set(currentIndex, heap.get(parentIndex));
                heap.set(parentIndex, temp);
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }
    public int extractMax() {
        if (heap.isEmpty()) {
            return -1;
        }
        int max = heap.get(0);
        int last = heap.remove(heap.size() - 1);
        if (!heap.isEmpty()) {
            heap.set(0, last);
            int currentIndex = 0;
            int size = heap.size();
            while (true) {
                int leftChild = 2 * currentIndex + 1;
                int rightChild = 2 * currentIndex + 2;
                int largest = currentIndex;
                if (leftChild < size && heap.get(leftChild) > heap.get(largest)) {
                    largest = leftChild;
                }
                if (rightChild < size && heap.get(rightChild) > heap.get(largest)) {
                    largest = rightChild;
                }
                if (largest != currentIndex) {
                    int temp = heap.get(currentIndex);
                    heap.set(currentIndex, heap.get(largest));
                    heap.set(largest, temp);
                    currentIndex = largest;
                } else {
                    break;
                }
            }
        }
        return max;
    }
    public int getMax() {
        if (heap.isEmpty()) {
            return -1;
        }
        return heap.get(0);
    }
}