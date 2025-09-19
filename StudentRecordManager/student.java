public class Student {
    int id;
    String name;
    int age;
    String grade;
    Student next; // <-- point to the next Student, not String

    // Constructor
    public Student(int id, String name, int age, String grade) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.grade = grade;
        
    }

    @Override
    public String toString() {
        return "ID: " + id 
             + ", Name: " + name 
             + ", Age: " + age 
             + ", Grade: " + grade;
    }
}
