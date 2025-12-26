// Subclass 2 demonstrating Inheritance and Polymorphism
public class Cat extends Animal {
    // Additional field specific to Cat
    private boolean isIndoor;
    
    // Constructor
    public Cat(String name, int age, boolean isIndoor) {
        super(name, age, "Cat"); // Call parent constructor
        this.isIndoor = isIndoor;
    }
    
    // Override method from parent class (Polymorphism)
    @Override
    public void makeSound() {
        System.out.println(name + " meows: Meow! Meow!");
    }
    
    // Override method from parent class (Polymorphism)
    @Override
    public void move() {
        System.out.println(name + " walks gracefully");
    }
    
    // Override protected method (Polymorphism)
    @Override
    protected void displayInfo() {
        super.displayInfo(); // Call parent method
        System.out.println("Indoor cat: " + isIndoor);
    }
    
    // Public method to access protected method
    public void showInfo() {
        displayInfo();
    }
}

