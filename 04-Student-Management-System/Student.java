public class Student {
    private int id;
    private String name;
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }
    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    public String toFileString() {
        return id + "," + name + "," + course + "," + marks;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Name: %-15s | Course: %-10s | Marks: %.2f",
                id, name, course, marks);
    }
}
