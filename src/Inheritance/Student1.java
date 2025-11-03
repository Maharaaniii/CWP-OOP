package Inheritance;

// Kelas publik Student Siswa MEWARISI extends dari kelas Person.
public class Student1 extends Person1 {
    private String studentId;
    
    // Konstruktor publik untuk kelas Student.
    public Student1(String name, int age, String studentId) {
        super(name, age);
        
        this.studentId = studentId;
       
    }

    // Metode publik Getter untuk membaca mengambil nilai dari studentId.
    public String getStudentId() {
        return this.studentId;
    }
    
}
