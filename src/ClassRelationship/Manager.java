package ClassRelationship;
// Kelas publik 'Manager' mewarisi extends dari kelas Employee.
public class Manager extends Employee {
    // Variabel privat yang menyimpan objek dari kelas Task.
    private Task task;
    // Konstruktor untuk kelas Manager.
    public Manager(String name) {
        super(name);
    }
    
    // Metode setter yang memungkinkan kita menetapkan atau mengubah tugas manajer.
    public void setTask(Task task) {
        this.task = task;
    }
    
    // Metode getter yang mengambil nama tugas yang saat ini ditugaskan.
    public String getTaskName() {
        return task.getName();
    }
    
    
}
