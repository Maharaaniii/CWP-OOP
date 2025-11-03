package ClassRelationship;
// Kelas publik 'Department' mendefinisikan sebuah entitas departemen.
public class Department {
    private String departmentName;
    private Manager manager;

    // Menyimpan nilai parameter 'name' ke variabel anggota 'departmentName'.
    public Department(String name) {
        this.departmentName = name;
    }
    
    // Menetapkan objek Manager yang diterima sebagai parameter
    public void setManager(Manager manager) {
        this.manager = manager;
    }
    
    // Pengecekan keamanan: Memeriksa apakah variabel 'manager' telah diinisialisasi
    public String getManagerName() {
        if (manager != null) {
            return manager.getName();
        }
        return "No manager assigned";
        // Jika manajer adalah null (belum ditetapkan), kembalikan pesan default.
    }
    
}
