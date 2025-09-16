/**
 * Human Class - This represents a person with basic information
 * 
 * CONCEPTS
 * - A class is like a blueprint or template for creating objects
 * - Think of it like a cookie cutter - you can make many cookies (objects) from one cutter (class)
 * - Each object can have different values for the same attributes
 */
class Human {
    
    // ===== ATTRIBUTES  =====
    // These are like the "characteristics" or "properties" that every Human has
    
    /**
     * Attribute 1: name - This stores the person's name
     * 'private' means only this class can directly access it (encapsulation!)
     * String is the data type for text
     */
    private String name;
    
    /**
     * Attribute 2: age - This stores how old the person is
     * int means integer (whole numbers like 15, 16, 17...)
     */
    private int age;
    
    /**
     * Attribute 3: occupation - This stores what job or role the person has
     * Could be "student", "teacher", "doctor", etc.
     */
    private String occupation;
    
    // ===== CONSTRUCTOR =====
    /**
     * This is a special method that runs when we create a new Human object
     * It's like filling out a form with someone's basic information
     * 
     *  name - the person's name
     *  age - how old they are
     *  occupation - what they do for work/school
     */
    public Human(String name, int age, String occupation) {
        // 'this' refers to the current object being created
        this.name = name;             // Set the object's name to what was passed in
        this.age = age;               // Set the object's age
        this.occupation = occupation; // Set the object's occupation
        
        // Let's print a message when someone is "born" (object is created)
        System.out.println("✨ A new Human named " + name + " has been created!");
    }
    
    // ===== METHODS =====
    // Methods are like "actions" or "behaviors" that our Human can do
    
    /**
     * Method 1: introduceMyself() - Makes the person say hello and share their info
     * This doesn't return anything (void) and doesn't need any parameters
     */
    public void introduceMyself() {
        System.out.println("Hello! My name is " + name + ". I'm " + age + 
                         " years old and I work as a " + occupation + ".");
    }
    
    /**
     * Method 2: celebrateBirthday() - Makes the person have a birthday (age goes up by 1)
     * This shows how methods can change the object's attributes
     */
    public void celebrateBirthday() {
        age = age + 1;  // Same as: age++; or age += 1;
        System.out.println("🎂 Happy Birthday " + name + "! You are now " + age + " years old!");
    }
    
    /**
     * Method 3: changeJob() - Allows the person to get a new job/occupation
     * This method takes a parameter (newJob) and uses it to update the occupation
     * 
     * @param newJob - the new occupation for this person
     */
    public void changeJob(String newJob) {
        String oldJob = occupation;  // Remember the old job
        occupation = newJob;         // Update to the new job
        System.out.println("📝 " + name + " changed jobs from " + oldJob + " to " + newJob + "!");
    }
    
    // ===== GETTER METHODS =====
    /**
     * These are special methods that let other classes safely access our private attributes
     * Think of them as "read-only" access to the information
     */
    
    public String getName() {
        return name;  // Return the person's name
    }
    
    public int getAge() {
        return age;   // Return the person's age
    }
    
    public String getOccupation() {
        return occupation;  // Return the person's job
    }
    
    // ===== SETTER METHODS =====
    /**
     * These let other classes safely change our private attributes
     * We can add validation here to make sure the data makes sense
     */
    
    public void setName(String newName) {
        if (newName != null && !newName.trim().isEmpty()) {  // Make sure name isn't empty
            this.name = newName;
        } else {
            System.out.println("❌ Error: Name cannot be empty!");
        }
    }
    
    public void setAge(int newAge) {
        if (newAge >= 0 && newAge <= 150) {  // Make sure age is reasonable
            this.age = newAge;
        } else {
            System.out.println("❌ Error: Age must be between 0 and 150!");
        }
    }
    
    public void setOccupation(String newOccupation) {
        if (newOccupation != null && !newOccupation.trim().isEmpty()) {
            this.occupation = newOccupation;
        } else {
            System.out.println("❌ Error: Occupation cannot be empty!");
        }
    }
}

/*
 * 🎓 LEARNING SUMMARY:
 * 
 * 1. CLASSES are blueprints for creating objects (like a cookie cutter)
 * 2. OBJECTS are individual instances created from a class (like the actual cookies)
 * 3. ATTRIBUTES are the characteristics/properties that objects have (name, age, etc.)
 * 4. METHODS are actions/behaviors that objects can perform (introduce, birthday, etc.)
 * 5. CONSTRUCTORS are special methods that run when creating new objects
 * 6. ENCAPSULATION means keeping attributes private and accessing them through methods
 * 7. GETTER/SETTER methods provide safe access to private attributes
 * 
 * 🔥 KEY CONCEPTS:
 * - 'private' = only this class can access it directly
 * - 'public' = other classes can access it
 * - 'void' = method doesn't return anything
 * - 'this' = refers to the current object
 * 
 * 💡 THINK ABOUT IT:
 * - How is this similar to describing real people?
 * - What other attributes could a Human have?
 * - What other methods (actions) could a Human perform?
 * - How could you create a Student class that extends Human?
 */
