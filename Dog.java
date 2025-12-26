// Subclass 1 demonstrating Inheritance and Polymorphism
public class Dog extends Animal {
    // Additional field specific to Dog
    private String breed;
    
    // Constructor
    public Dog(String name, int age, String breed) {
        super(name, age, "Dog"); // Call parent constructor
        this.breed = breed;
    }
    
    // Override method from parent class (Polymorphism)
    @Override
    public void makeSound() {
        System.out.println(name + " barks: Woof! Woof!");
    }
    
    // Override method from parent class (Polymorphism)
    @Override
    public void move() {
        System.out.println(name + " runs on four legs");
    }
    
    // Override protected method (Polymorphism)
    @Override
    protected void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Breed: " + breed);
    }
    
    // Public method to access protected method
    public void showInfo() {
        displayInfo();
    }
}

