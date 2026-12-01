public class RabbitProblem {
    public static long rabbitPairsIterative(int months) {
        if (months < 0) {
            throw new IllegalArgumentException("Months must be non-negative");
        }
        if (months == 0) {
            return 0L;
        }
        if (months == 1) {
            return 1L;
        }

        long prevTwo = 0L; // F(0)
        long prevOne = 1L; // F(1)

        for (int month = 2; month <= months; month++) {
            long current = prevOne + prevTwo;
            prevTwo = prevOne;
            prevOne = current;
        }
        return prevOne;
    }

    public static void main(String[] args) {
        CircularDoublyLinkedList<Integer> cdll = new CircularDoublyLinkedList<>();
        cdll.addLast(10);
        cdll.addFirst(5);
        cdll.addLast(20);
        System.out.println("CDLL first/last: " + cdll.peekFirst() + ", " + cdll.peekLast());

        LinkedListStack<String> stack = new LinkedListStack<>();
        stack.push("A");
        stack.push("B");
        System.out.println("Stack pop: " + stack.pop());

        LinkedListFIFOQueue<String> queue = new LinkedListFIFOQueue<>();
        queue.enqueue("First");
        queue.enqueue("Second");
        System.out.println("Queue dequeue: " + queue.dequeue());

        System.out.println("Rabbit pairs after 10 months: " + rabbitPairsIterative(10));
    }
}