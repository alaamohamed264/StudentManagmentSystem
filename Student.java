import java.util.ArrayList;

public class Student {
    int id;
    String name;
    ArrayList<Subject> subjects = new ArrayList<>();

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void addSubject(Subject s) {
        subjects.add(s);
    }

    public double calculateGPA() {
        if (subjects.isEmpty()) return 0.0;
        double totalPts = 0;
        int totalHrs = 0;
        for (Subject s : subjects) {
            totalPts += (s.grade * s.hours);
            totalHrs += s.hours;
        }
        return totalHrs == 0 ? 0.0 : totalPts / totalHrs;
    }
}