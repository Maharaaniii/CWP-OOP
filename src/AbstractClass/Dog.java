package AbstractClass;
// Kelas Dog adalah kelas konkrit yang mewarisi (extends) dari kelas abstrak Animal.
public class Dog extends Animal {

    public String makeSound(String name) {
        // Logika spesifik untuk Dog: Menggabungkan nama dengan suara "Woof!"
        return name + " says Woof!";
    }
}
