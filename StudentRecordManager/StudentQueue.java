import java.util.LinkedList;
import java.util.Queue;

public class StudentQueue {
    Queue<Student> queue = new LinkedList<>();

    public void enqueue(Student s) {
        queue.add(s);
    }

    public Student dequeue() {
        return queue.poll();
    }

    public void displayQueue() {
        if (queue.isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }
        System.out.println("Students in queue:");
        for (Student s : queue) {
            System.out.println(s);
        }
    }
}
