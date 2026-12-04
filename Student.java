public class Student {
    private final int id;
    private String name;
    private double mathGrade;
    private double scienceGrade;
    private static int studentCount;

    public Student(int id, String name) {
        this(id, name, 0.0, 0.0);
    }

    public Student(int id, String name, double mathGrade, double scienceGrade) {
        this.id = id;
        this.name = name;
        setMathGrade(mathGrade);
        setScienceGrade(scienceGrade);
        studentCount++;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMathGrade() {
        return mathGrade;
    }

    public void setMathGrade(double mathGrade) {
        if (mathGrade >= 0 && mathGrade <= 100) {
            this.mathGrade = mathGrade;
        } else {
            System.out.println("Invalid grade. Grade unchanged.");
        }
    }

    public double getScienceGrade() {
        return scienceGrade;
    }

    public void setScienceGrade(double scienceGrade) {
        if (scienceGrade >= 0 && scienceGrade <= 100) {
            this.scienceGrade = scienceGrade;
        } else {
            System.out.println("Invalid grade. Grade unchanged.");
        }
    }

    public double getAverage() {
        return (mathGrade + scienceGrade) / 2.0;
    }

    public String getStatus() {
        return getAverage() >= 60 ? "Pass" : "Fail";
    }

    public void displayInfo() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Math Grade: " + mathGrade);
        System.out.println("Science Grade: " + scienceGrade);
        System.out.println("Average: " + getAverage());
        System.out.println("Status: " + getStatus());
    }

    public static int getStudentCount() {
        return studentCount;
    }
}