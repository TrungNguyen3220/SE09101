package model;

public class Student implements Comparable<Student> {
    private String id;
    private String name;
    private double marks;

    public Student(String id, String name, double marks) {
        this.id = id.trim();
        this.name = name.trim();
        setMarks(marks);
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name.trim();
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        if (Double.isNaN(marks) || Double.isInfinite(marks) || marks < 0.0 || marks > 10.0) {
            throw new IllegalArgumentException("Marks must be between 0.0 and 10.0.");
        }
        this.marks = marks;
    }


    public String getRank() {
        if (marks < 5.0) {
            return "Fail";
        } else if (marks < 6.5) {
            return "Medium";
        } else if (marks < 7.5) {
            return "Good";
        } else if (marks < 9.0) {
            return "Very Good";
        } else {
            return "Excellent";
        }
    }

    @Override
    public int compareTo(Student other) {
        // Sắp xếp giảm dần theo điểm; nếu bằng điểm thì tăng dần theo ID
        int markCmp = Double.compare(other.marks, this.marks);
        if (markCmp != 0) {
            return markCmp;
        }
        return this.id.compareToIgnoreCase(other.id);
    }

    @Override
    public String toString() {
        return String.format("%-10s | %-22s | %5.2f | %-10s", id, name, marks, getRank());
    }
}