package saya;

public abstract class Human {
    protected int age;
    protected String name;
    protected boolean isCitizen;

    public Human(int age, String name, boolean isCitizen) {
        this.age = age;
        this.name = name;
        this.isCitizen = isCitizen;
    }

    public void printInfo() {
        System.out.println("Age: " + age);
        System.out.println("Name: " + name);
        System.out.println("isCitizen: " + isCitizen);
    }

    public String getRole() {
        return "I am human";
    }


    public abstract void dailyRoutine();


    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public boolean isCitizen() { return isCitizen; }
    public void setIsCitizen(boolean isCitizen) { this.isCitizen = isCitizen; }
}
