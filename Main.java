// Main class to demonstrate all OOP principles
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Demonstrating OOP Principles ===\n");
        
        // Creating objects of subclasses (Inheritance)
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        Cat cat = new Cat("Whiskers", 2, true);
        
        System.out.println("--- Dog Object ---");
        // Using public methods (Encapsulation)
        dog.makeSound(); // Polymorphism - calls Dog's overridden method
        dog.move(); // Polymorphism - calls Dog's overridden method
        dog.showInfo(); // Accessing protected method through public method
        
        System.out.println("\n--- Cat Object ---");
        // Using public methods (Encapsulation)
        cat.makeSound(); // Polymorphism - calls Cat's overridden method
        cat.move(); // Polymorphism - calls Cat's overridden method
        cat.showInfo(); // Accessing protected method through public method
        
        System.out.println("\n--- Demonstrating Polymorphism with Parent Reference ---");
        // Polymorphism: Using parent class reference
        Animal animal1 = new Dog("Max", 4, "German Shepherd");
        Animal animal2 = new Cat("Luna", 1, false);
        
        animal1.makeSound(); // Calls Dog's overridden method
        animal2.makeSound(); // Calls Cat's overridden method
        
        // Accessing public field (Encapsulation)
        System.out.println("\nDog's name (public field): " + dog.name);
        System.out.println("Cat's name (public field): " + cat.name);
        
        // Accessing private field through public method (Encapsulation)
        System.out.println("\n" + dog.getSpeciesInfo());
        System.out.println(cat.getSpeciesInfo());
    }
}

