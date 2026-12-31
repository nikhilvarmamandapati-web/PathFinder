
public class Student {
    private String name;
    private int age;
    private String educationLevel;

    public Student(String name, int age, String educationLevel) {
        this.name = name;
        this.age = age;
        this.educationLevel = educationLevel;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getEducationLevel() {
        return educationLevel;
    }

    public void displayDetails() {
        System.out.println("\n----- Student Details -----");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Education Level: " + educationLevel);
    }
}
