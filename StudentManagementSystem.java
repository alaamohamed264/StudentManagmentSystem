import java.util.ArrayList;

public class StudentManagementSystem {
    ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student s) {
        studentList.add(s);
    }

    public Student searchStudent(int id) {
        for (Student s : studentList) {
            if (s.id == id) return s;
        }
        return null;
    }

    public boolean removeStudent(int id) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).id == id) {
                studentList.remove(i);
                return true;
            }
        }
        return false;
    }
}