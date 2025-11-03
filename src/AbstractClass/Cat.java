package AbstractClass;
// Kelas Cat mewarisi extends dari kelas abstrak Animal.
public class Cat extends Animal {
// Implementasi metode abstrak makeSound() yang diwarisi dari Animal.
    public String makeSound(String name) {
        // Logika spesifik untuk Cat: Menggabungkan nama dengan suara "Meow!"
        return name + " says Meow!";
    }
}
