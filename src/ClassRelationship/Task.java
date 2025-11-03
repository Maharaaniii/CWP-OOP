package ClassRelationship;
// Kelas publik Task mendefinisikan sebuah entitas Tugas atau Pekerjaan.
public class Task {
    private String taskName;
    
    // Konstruktor publik untuk kelas Task.
    public Task(String taskName) {
        this.taskName = taskName;
    }
    
    // Metode publik untuk mendapatkan membaca nama tugas.
    public String getName() {
        return taskName;
    }
    
}
