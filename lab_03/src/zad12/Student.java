package zad12;

public class Student {
    private String name;
    private final int albumNumber;
    static int numberOfStudents;

    public Student(String name, int albumNumber) {
        setName(name);
        this.albumNumber = albumNumber;
        numberOfStudents++;
    }

    public String getName() {
        return name;
    }

    public int getAlbumNumber() {
        return albumNumber;
    }

    private void setName(String name) {
        if (!name.isEmpty()) {
            this.name = name;
        }
    }

    public void takeCourse(Course course){
        course.apply(this);
    }
}
