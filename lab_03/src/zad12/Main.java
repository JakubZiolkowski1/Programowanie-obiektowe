package zad12;

public class Main {
    public static void main(String[] args) {
        Course course = new Course("Programowanie okiektowe", 24);
        Student student = new Student("Superstudent", 280123);

        student.takeCourse(course);
    }
}
