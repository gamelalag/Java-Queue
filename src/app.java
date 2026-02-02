public class app {
    static void main(String[] args) {
        MyLinkedListQueue queue = new MyLinkedListQueue();
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.dequeue();
        System.out.println(queue.dequeue().key);
        System.out.println(queue.isEmpty());
        System.out.println();
    }
}
