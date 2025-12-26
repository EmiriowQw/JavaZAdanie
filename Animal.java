// Base class demonstrating Encapsulation with different visibility modifiers
public class Animal {
    // Public field - accessible from anywhere
    public String name;
    
    // Protected field - accessible in subclasses and same package
    protected int age;
    
    // Private field - only accessible within this class
    private String species;
    
    // Constructor
    public Animal(String name, int age, String species) {
        this.name = name;
        this.age = age;
        this.species = species;
    }
    
    // Public method - accessible from anywhere
    public void makeSound() {
        System.out.println(name + " makes a sound");
    }
    
    // Protected method - accessible in subclasses
    protected void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    
    // Private method - only accessible within this class
    private String getSpecies() {
        return species;
    }
    
    // Public getter for private field (Encapsulation)
    public String getSpeciesInfo() {
        return "Species: " + getSpecies();
    }
    
    // Method to be overridden in subclasses (Polymorphism)
    public void move() {
        System.out.println(name + " moves");
    }
}

