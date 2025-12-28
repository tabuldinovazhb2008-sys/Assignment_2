package saya;

public final class Student extends Human implements IStudy {
    private String faculty;
    private float scholarship;
    public static final String UNIVERSITY = "AITU";
    public final int studentId; // финальное поле

    public Student(int age, String name, boolean isCitizen, String faculty, float scholarship, int studentId) {
        super(age, name, isCitizen);
        this.faculty = faculty;
        this.scholarship = scholarship;
        this.studentId = studentId;
    }

    @Override
    public void dailyRoutine() {
        System.out.println(name + " wakes up late, studies, and goes to the library.");
    }

    @Override
    public void study() {
        System.out.println(name + " is studying.");
    }

    @Override
    public void attendLecture() {
        System.out.println(name + " is attending a lecture.");
    }

    public final void showStudentId() {
        System.out.println("Student ID: " + studentId);
    }
}
