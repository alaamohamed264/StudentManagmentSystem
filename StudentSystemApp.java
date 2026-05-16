import java.util.ArrayList;

class StudentManagementSystem {
    ArrayList<Student> studentList = new ArrayList<>();

    public void addStudent(Student s) { studentList.add(s); }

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

    // الميثود اللي كانت ناقصة ومسببة إيرور
    public void displayAllStudents() {
        for (Student s : studentList) {
            System.out.println("ID: " + s.id + ", Name: " + s.name + ", GPA: " + s.calculateGPA());
        }
    }
}