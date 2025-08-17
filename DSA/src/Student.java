import java.util.Arrays;

public class Student {
    private String cne, fullName;
    private double[] marks;

    public Student() {
        this.marks = new double[6];
    }

    public Student(String cne, String fullName) {
        this.cne = cne;
        this.fullName = fullName;
        this.marks = new double[6];
    }

    public String getCne() {
        return cne;
    }

    public void setCne(String cne) {
        this.cne = cne;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public double[] getMarks() {
        return marks;
    }

    public void setMarks(double[] marks) {
        this.marks = marks;
    }

    @Override
    public String toString() {
        return "Student{" +
                "cne='" + cne + '\'' +
                ", fullName='" + fullName + '\'' +
                ", marks=" + Arrays.toString(marks) +
                '}';
    }
}
