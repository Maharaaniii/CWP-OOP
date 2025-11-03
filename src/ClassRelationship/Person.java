package ClassRelationship;
// Kelas publik Person adalah kelas dasar dalam hierarki.
public class Person {
    private String name;

    // Konstruktor publik untuk kelas Person.
    public Person(String name) {
        this.name = name;
    }

    // Metode publik untuk mendapatkan nama orang.
    public String getName() {
        return name;
    }
}
