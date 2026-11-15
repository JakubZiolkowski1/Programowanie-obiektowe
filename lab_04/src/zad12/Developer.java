package zad12;

public class Developer extends Employee{
    private String techStack;

    public Developer(String name, double salary, String techStack) {
        super(name, salary);
        this.techStack = techStack;
    }

    @Override
    public void work(){
        System.out.println(this.getName() + " is working with " + this.techStack);
    }
}
