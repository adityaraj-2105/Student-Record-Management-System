import java.util.ArrayList;

public class StudentManager {
    private ArrayList<student> students = new ArrayList<>(); //student in green is "generics" and student in cyan is "variable"

    public void addStudent(student student) {
        students.add(student);
        System.out.println("Student added successfully.");
    }

    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No records found.");
            return;
        }
        for (student s : students) {
            System.out.println(s);
        }
    }

    public void deleteStudent(int id) {
        students.removeIf(s -> s.getId() == id);
        System.out.println("Student deleted if existed.");
    }
}