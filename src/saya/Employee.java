package saya;

public class Employee extends Human implements IWork, IStudy {
    private String jobTitle;
    private float salary;

    public Employee(int age, String name, boolean isCitizen, String jobTitle, float salary) {
        super(age, name, isCitizen);
        this.jobTitle = jobTitle;
        this.salary = salary;
    }

    @Override
    public void dailyRoutine() {
        System.out.println(name + " wakes up early, goes to the office, and attends meetings.");
    }

    @Override
    public void study() {
        System.out.println(name + " is attending work-related training.");
    }

    @Override
    public void attendLecture() {
        System.out.println(name + " attends a work lecture.");
    }

    @Override
    public void work() {
        System.out.println(name + " is working as " + jobTitle);
    }

    @Override
    public void takeBreak() {
        System.out.println(name + " is taking a coffee break.");
    }
}
