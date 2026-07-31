import dao.StudentDAO;
import model.Student;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Main {
    static void main() throws IOException {
        var br = new BufferedReader(new InputStreamReader(System.in));
        System.out.printf("%n");
        System.out.printf("╔══════════════════════════════════════════════════════════════╗%n");
        System.out.printf("║ %-60s ║%n", "               STUDENT MANAGEMENT               ");
        System.out.printf("╠══════╦═══════════════════════════════════════════════════════╣%n");
        System.out.printf("║ %-4s ║ %-53s ║%n", "1.", "Add Student");
        System.out.printf("║ %-4s ║ %-53s ║%n", "2.", "View Students");
        System.out.printf("║ %-4s ║ %-53s ║%n", "3.", "Search Student");
        System.out.printf("║ %-4s ║ %-53s ║%n", "4.", "Update Student");
        System.out.printf("║ %-4s ║ %-53s ║%n", "5.", "Delete Student");
        System.out.printf("║ %-4s ║ %-53s ║%n", "6.", "Exit");
        System.out.printf("╚══════╩═══════════════════════════════════════════════════════╝%n");
        System.out.print("➜ Enter your choice: ");
        int choice = Integer.parseInt(br.readLine());

        switch (choice) {
            case 1:
                var student = new Student();
                System.out.println("Enter Student Name: ");
                student.setName(br.readLine());

                System.out.println("Enter Student Age: ");
                student.setAge(Integer.parseInt(br.readLine()));

                System.out.println("Enter Student Course: ");
                student.setCourse(br.readLine());

                StudentDAO.addStudent(student);
                break;
            case 2:
                StudentDAO.show();
                break;
            case 3:
                System.out.print("Enter student ID : ");
                int id = Integer.parseInt(br.readLine());
                StudentDAO.findStudentById(id);
                break;
            case 4:
                var s = new Student();
                System.out.print("Enter student ID : ");
                int sId = Integer.parseInt(br.readLine());

                System.out.println("Enter student Name : ");
                s.setName(br.readLine());

                System.out.println("Enter student Age : ");
                s.setAge(Integer.parseInt(br.readLine()));

                System.out.println("Enter student Course : ");
                s.setCourse(br.readLine());

                StudentDAO.updateStudent(sId, s);
                break;
            case 5:
                System.out.println("Enter student ID : ");
                int studentID = Integer.parseInt(br.readLine());
                StudentDAO.deleteStudent(studentID);
                break;
            case 6:
                System.out.println("Bye!");
                break;
            default:
                System.out.println("Invalid choice.");
        }
    }
}
