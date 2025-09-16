// Exercise1.java - This is our main class where the program starts
public class Exercise1 {
    
    /**
     * The main method - this is where Java starts running our program
     * Think of it as the "entry point" or the first thing that happens
     */
    public static void main(String[] args) {
        
        // Let's print a welcome message to make it friendly!
        System.out.println(" Welcome to the Human Class Exercise! ");
        System.out.println("We're going to create 3 different Human objects and learn about them!\n");
        
        // Creating 3 different objects as requested (requirement #5)
              
        // Object 1: A typical teenager who might be learning this
        Human student = new Human("Alex", 16, "High School Student");
            
        // Now let's demonstrate all the methods for each person

        
        // Demonstrating methods for the student
        System.out.println("🎓 Now meet our student:");
        student.introduceMyself();
        student.celebrateBirthday();
        student.changeJob("College Freshman");
        System.out.println(); // Empty line for spacing
          
        // Let's show the final state of all our objects
        System.out.println("=== Final Information Summary ===");
        System.out.println("Alex is now " + student.getAge() + " and works as: " + student.getOccupation());
        
        System.out.println("\n Thanks for learning about Java classes with us! ");
    }
}
