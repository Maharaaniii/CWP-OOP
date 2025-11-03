package ClassRelationship;

// Kelas publik Project mendefinisikan sebuah entitas Proyek.
public class Project {
    private String projectName;
    private Employee leader;
    
    // Konstruktor publik untuk kelas Project.
    public Project(String projectName, Employee leader) {
        this.projectName = projectName;
        this.leader = leader;
    }
    
    // Metode publik untuk mendapatkan nama pemimpin proyek.
    public String getLeaderName() {
        return leader.getName();
    }
    
}
