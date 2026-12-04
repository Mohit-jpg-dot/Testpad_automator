class MyQueue {
    private java.util.Stack<Integer> s1;
    private java.util.Stack<Integer> s2;
    public MyQueue() {
        s1 = new java.util.Stack<>();
        s2 = new java.util.Stack<>();
    }
    public void enqueue(int x) {
        s1.push(x);
    }
    public int dequeue() {
        if (s2.isEmpty()) {
            if (s1.isEmpty()) {
                return -1;
            }
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }
        return s2.pop();
    }
}