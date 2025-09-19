import java.util.Stack;

public class StudentStack {
    Stack<Student> stack = new Stack<>();

    public void push(Student s) {
        stack.push(s);
    }

    public Student pop() {
        if (stack.isEmpty()) return null;
        return stack.pop();
    }

    public boolean isEmpty() {
        return stack.isEmpty();
    }
}
