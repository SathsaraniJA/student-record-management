public class StudentLinkedList {
    Student head; // Head of the linked list

    // Add a student at the end of the list
    public void addStudent(Student s) {
        if (head == null) {
            head = s;
        } else {
            Student temp = head;
            while (temp.next != null) {
                temp = temp.next;
            }
            temp.next = s;
        }
    }

    // Display all students
    public void displayStudents() {
        if (head == null) {
            System.out.println("No students found!");
            return;
        }
        Student temp = head;
        while (temp != null) {
            System.out.println(temp); // Calls Student.toString()
            temp = temp.next;
        }
    }

    // Delete a student by ID and return the removed student
    public Student deleteStudent(int id) {
        if (head == null) return null;

        // If the head is the student to delete
        if (id == head.id) {
            Student removed = head;
            head = head.next;
            removed.next = null;
            return removed;
        }

        // Search for student in the list
        Student temp = head;
        while (temp.next != null && temp.next.id != id) {
            temp = temp.next;
        }

        if (temp.next != null) {
            Student removed = temp.next;
            temp.next = temp.next.next;
            removed.next = null;
            return removed;
        }

        // Student not found
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("StudentLinkedList{ ");
        Student temp = head;
        while (temp != null) {
            sb.append(temp.toString()).append(" -> ");
            temp = temp.next;
        }
        sb.append("null }");
        return sb.toString();
    }
}