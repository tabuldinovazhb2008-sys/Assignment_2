package saya;

public class Main {
    public static void main(String[] args) {


        Human studentHuman = new Student(20, "Asel", true, "CS", 50000f, 101);
        Human employeeHuman = new Employee(25, "Bibi", true, "Teacher", 300000f);


        Student student = new Student(21, "Dana", true, "IT", 60000f, 102);
        Employee employee = new Employee(22, "Ali", true, "Engineer", 320000f);


        IStudy studyStudent = new Student(19, "Madina", true, "Math", 45000f, 103);
        IWork workEmployee = new Employee(30, "Akbolat", true, "Manager", 500000f);


        System.out.println("\n--- STUDENT ---");
        studentHuman.printInfo();
        System.out.println(studentHuman.getRole());
        studentHuman.dailyRoutine();


        System.out.println("\n--- EMPLOYEE ---");
        employeeHuman.printInfo();
        System.out.println(employeeHuman.getRole());
        employeeHuman.dailyRoutine();


        System.out.println("\n--- STUDENT ---");
        student.printInfo();
        System.out.println(student.getRole());
        student.dailyRoutine();
        student.study();
        student.attendLecture();
        student.showStudentId();


        System.out.println("\n--- EMPLOYEE ---");
        employee.printInfo();
        System.out.println(employee.getRole());
        employee.dailyRoutine();
        employee.study();
        employee.attendLecture();
        employee.work();
        employee.takeBreak();


        System.out.println("\n--- STUDENT (Interface) ---");
        studyStudent.study();
        studyStudent.attendLecture();


        System.out.println("\n--- EMPLOYEE (Interface) ---");
        workEmployee.work();
        workEmployee.takeBreak();
    }
}
