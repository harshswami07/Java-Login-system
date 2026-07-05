public class Student {

    int rollNo;
    String name;
    String branch;
    int semester;

    public Student(int rollNo, String name, String branch, int semester) {
        this.rollNo = rollNo;
        this.name = name;
        this.branch = branch;
        this.semester = semester;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Branch: " + branch);
        System.out.println("Semester: " + semester);
    }
}