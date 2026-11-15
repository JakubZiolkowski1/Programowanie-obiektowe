package zad12;

public class Course {
    private final String name;
    private final int maxStudents;
    private static int numberOfCreatedCourses;

    public Course(String name, int maxStudents) {
        this.name = name;
        this.maxStudents = maxStudents;
    }

    public String getName() {
        return name;
    }

    public static int getNumberOfCreatedCourses() {
        return numberOfCreatedCourses;
    }

    public boolean apply(Student student){
        if (this.maxStudents >= numberOfCreatedCourses) {
            return false;
        }
        numberOfCreatedCourses++;

        return true;
    }
}
