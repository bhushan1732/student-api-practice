public class App {
    public static void main(String[] args) {
        StudentService service = new StudentService();
        service.addStudent(new Student(1, "Bhushan"));

        System.out.println("Total students: " + service.getAllStudents().size());
        service.findById(1).ifPresent(s ->
            System.out.println("Found student: " + s.getName())
        );
    }
}
