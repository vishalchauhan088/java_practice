/*
 * TASK: Private Fields and Encapsulation - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand encapsulation principles with private fields
 * - Implement proper data hiding techniques
 * - Practice controlled access through public methods
 * - Integrate polymorphism and interfaces with encapsulation
 * - Create absurd variations of encapsulation
 * 
 * EXERCISES TO COMPLETE:
 * 1. Create a BankAccount class with private fields and controlled access
 * 2. Implement a Student class with private fields and validation
 * 3. Build a SecretAgent class with hidden identity fields
 * 4. Create a PolymorphicShape class using interfaces and private fields
 * 5. Implement an AbsurdEncapsulation class with extreme data hiding
 * 
 * HINT: Remember that private fields can only be accessed within the same class!
 */

import java.util.*;

// ===== EXERCISE 1: BankAccount with Private Fields =====
// TASK: Create a BankAccount class with proper encapsulation

class BankAccount {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private keyword for fields that should be hidden
    // You need fields for:
    // - accountNumber (String)
    // - balance (double)
    // - ownerName (String)
    // - isActive (boolean)
    // - transactionHistory (List<String>)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all private fields in the constructor
    // Validate that accountNumber is not null and balance is non-negative
    
    // TODO: IMPLEMENT PUBLIC METHODS FOR CONTROLLED ACCESS
    // HINT: Create getters and setters with validation
    
    public String getAccountNumber() {
        // TODO: RETURN ACCOUNT NUMBER
    }
    
    public double getBalance() {
        // TODO: RETURN CURRENT BALANCE
    }
    
    public String getOwnerName() {
        // TODO: RETURN OWNER NAME
    }
    
    public boolean isActive() {
        // TODO: RETURN ACCOUNT STATUS
    }
    
    public void deposit(double amount) {
        // TODO: IMPLEMENT DEPOSIT WITH VALIDATION
        // Check if amount is positive and account is active
        // Update balance and add transaction to history
    }
    
    public boolean withdraw(double amount) {
        // TODO: IMPLEMENT WITHDRAWAL WITH VALIDATION
        // Check if amount is positive, account is active, and sufficient balance
        // Update balance and add transaction to history
        // Return true if successful, false otherwise
    }
    
    public List<String> getTransactionHistory() {
        // TODO: RETURN COPY OF TRANSACTION HISTORY
        // HINT: Return a new list to prevent external modification
    }
    
    public void deactivateAccount() {
        // TODO: DEACTIVATE THE ACCOUNT
        // Set isActive to false and add deactivation to history
    }
}

// ===== EXERCISE 2: Student Class with Private Fields =====
// TASK: Create a Student class with private fields and validation

class Student {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private keyword for all fields
    // You need fields for:
    // - studentId (String)
    // - name (String)
    // - age (int)
    // - grades (Map<String, Double>)
    // - isEnrolled (boolean)
    // - secretNotes (List<String>) - for absurd challenge
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields and validate input
    
    // TODO: IMPLEMENT PUBLIC METHODS
    
    public String getStudentId() {
        // TODO: RETURN STUDENT ID
    }
    
    public String getName() {
        // TODO: RETURN STUDENT NAME
    }
    
    public int getAge() {
        // TODO: RETURN STUDENT AGE
    }
    
    public void setAge(int age) {
        // TODO: SET AGE WITH VALIDATION
        // Check if age is between 5 and 100
    }
    
    public void addGrade(String subject, double grade) {
        // TODO: ADD GRADE WITH VALIDATION
        // Check if subject is not null and grade is between 0.0 and 100.0
        // Add to grades map
    }
    
    public double getGrade(String subject) {
        // TODO: GET GRADE FOR SUBJECT
        // Return -1.0 if subject doesn't exist
    }
    
    public double getAverageGrade() {
        // TODO: CALCULATE AVERAGE GRADE
        // Return average of all grades, 0.0 if no grades
    }
    
    public boolean isEnrolled() {
        // TODO: RETURN ENROLLMENT STATUS
    }
    
    public void enroll() {
        // TODO: ENROLL THE STUDENT
        // Set isEnrolled to true
    }
    
    public void dropOut() {
        // TODO: DROP OUT THE STUDENT
        // Set isEnrolled to false
    }
    
    // ABSURD METHOD: Add secret notes that only the student knows
    public void addSecretNote(String note) {
        // TODO: ADD SECRET NOTE
        // Add note to secretNotes list
    }
    
    public List<String> getSecretNotes() {
        // TODO: RETURN SECRET NOTES
        // Return copy of secretNotes list
    }
}

// ===== EXERCISE 3: SecretAgent Class with Hidden Identity =====
// TASK: Create a SecretAgent class with extreme encapsulation

class SecretAgent {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: All fields should be private for maximum security
    // You need fields for:
    // - realName (String)
    // - codeName (String)
    // - clearanceLevel (int)
    // - missions (List<String>)
    // - isUndercover (boolean)
    // - secretWeapons (List<String>)
    // - encryptedData (String)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields and encrypt sensitive data
    
    // TODO: IMPLEMENT PUBLIC METHODS
    
    public String getCodeName() {
        // TODO: RETURN CODE NAME
        // Only return code name, never real name
    }
    
    public boolean hasClearance(int requiredLevel) {
        // TODO: CHECK CLEARANCE LEVEL
        // Return true if agent has sufficient clearance
    }
    
    public void addMission(String mission) {
        // TODO: ADD MISSION
        // Add mission to missions list
    }
    
    public List<String> getMissions() {
        // TODO: RETURN MISSIONS
        // Return copy of missions list
    }
    
    public void goUndercover() {
        // TODO: GO UNDERCOVER
        // Set isUndercover to true
    }
    
    public void returnFromUndercover() {
        // TODO: RETURN FROM UNDERCOVER
        // Set isUndercover to false
    }
    
    public boolean isUndercover() {
        // TODO: RETURN UNDERCOVER STATUS
    }
    
    public void addSecretWeapon(String weapon) {
        // TODO: ADD SECRET WEAPON
        // Add weapon to secretWeapons list
    }
    
    public List<String> getSecretWeapons() {
        // TODO: RETURN SECRET WEAPONS
        // Return copy of secretWeapons list
    }
    
    // ABSURD METHOD: Encrypt and decrypt data
    public void encryptData(String data) {
        // TODO: ENCRYPT DATA
        // Simple encryption: reverse the string and add "SECRET" prefix
    }
    
    public String getEncryptedData() {
        // TODO: RETURN ENCRYPTED DATA
    }
    
    public String decryptData() {
        // TODO: DECRYPT DATA
        // Reverse the encryption process
    }
}

// ===== EXERCISE 4: PolymorphicShape with Interfaces and Private Fields =====
// TASK: Integrate interfaces and polymorphism with encapsulation

interface Shape {
    double getArea();
    double getPerimeter();
    String getShapeType();
}

class Circle implements Shape {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for radius and other internal data
    // You need fields for:
    // - radius (double)
    // - color (String)
    // - isVisible (boolean)
    // - creationTime (long)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields and validate radius
    
    @Override
    public double getArea() {
        // TODO: CALCULATE AREA
        // Return Math.PI * radius * radius
    }
    
    @Override
    public double getPerimeter() {
        // TODO: CALCULATE PERIMETER
        // Return 2 * Math.PI * radius
    }
    
    @Override
    public String getShapeType() {
        return "Circle";
    }
    
    // TODO: IMPLEMENT PUBLIC METHODS
    
    public double getRadius() {
        // TODO: RETURN RADIUS
    }
    
    public void setRadius(double radius) {
        // TODO: SET RADIUS WITH VALIDATION
        // Check if radius is positive
    }
    
    public String getColor() {
        // TODO: RETURN COLOR
    }
    
    public void setColor(String color) {
        // TODO: SET COLOR
        // Validate color is not null
    }
    
    public boolean isVisible() {
        // TODO: RETURN VISIBILITY STATUS
    }
    
    public void hide() {
        // TODO: HIDE THE SHAPE
        // Set isVisible to false
    }
    
    public void show() {
        // TODO: SHOW THE SHAPE
        // Set isVisible to true
    }
    
    public long getCreationTime() {
        // TODO: RETURN CREATION TIME
    }
}

class Rectangle implements Shape {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for width, height, and other internal data
    // You need fields for:
    // - width (double)
    // - height (double)
    // - color (String)
    // - isVisible (boolean)
    // - creationTime (long)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields and validate dimensions
    
    @Override
    public double getArea() {
        // TODO: CALCULATE AREA
        // Return width * height
    }
    
    @Override
    public double getPerimeter() {
        // TODO: CALCULATE PERIMETER
        // Return 2 * (width + height)
    }
    
    @Override
    public String getShapeType() {
        return "Rectangle";
    }
    
    // TODO: IMPLEMENT PUBLIC METHODS
    
    public double getWidth() {
        // TODO: RETURN WIDTH
    }
    
    public double getHeight() {
        // TODO: RETURN HEIGHT
    }
    
    public void setDimensions(double width, double height) {
        // TODO: SET DIMENSIONS WITH VALIDATION
        // Check if both width and height are positive
    }
    
    public String getColor() {
        // TODO: RETURN COLOR
    }
    
    public void setColor(String color) {
        // TODO: SET COLOR
        // Validate color is not null
    }
    
    public boolean isVisible() {
        // TODO: RETURN VISIBILITY STATUS
    }
    
    public void hide() {
        // TODO: HIDE THE SHAPE
        // Set isVisible to false
    }
    
    public void show() {
        // TODO: SHOW THE SHAPE
        // Set isVisible to true
    }
    
    public long getCreationTime() {
        // TODO: RETURN CREATION TIME
    }
}

// ===== EXERCISE 5: AbsurdEncapsulation with Extreme Data Hiding =====
// TASK: Create an absurd encapsulation class with extreme data hiding

class AbsurdEncapsulation {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for all fields, including absurd ones
    // You need fields for:
    // - secretNumber (int)
    // - hiddenMessages (List<String>)
    // - isInvisible (boolean)
    // - quantumState (String)
    // - timeTravelData (Map<String, Object>)
    // - encryptedThoughts (String)
    // - parallelUniverseId (int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields with absurd values
    
    // TODO: IMPLEMENT ABSURD PUBLIC METHODS
    
    public void setSecretNumber(int number) {
        // TODO: SET SECRET NUMBER WITH ABSURD VALIDATION
        // Only accept numbers that are prime and greater than 1000
    }
    
    public int getSecretNumber() {
        // TODO: RETURN SECRET NUMBER
        // But only if the current time is even (seconds)
    }
    
    public void addHiddenMessage(String message) {
        // TODO: ADD HIDDEN MESSAGE
        // Only add messages that contain the word "secret"
    }
    
    public List<String> getHiddenMessages() {
        // TODO: RETURN HIDDEN MESSAGES
        // But only if the moon is full (simulate with random)
    }
    
    public void becomeInvisible() {
        // TODO: BECOME INVISIBLE
        // Set isInvisible to true and add to hiddenMessages
    }
    
    public void becomeVisible() {
        // TODO: BECOME VISIBLE
        // Set isInvisible to false
    }
    
    public boolean isInvisible() {
        // TODO: RETURN INVISIBILITY STATUS
    }
    
    public void setQuantumState(String state) {
        // TODO: SET QUANTUM STATE
        // Only accept "superposition", "entangled", or "collapsed"
    }
    
    public String getQuantumState() {
        // TODO: RETURN QUANTUM STATE
    }
    
    public void addTimeTravelData(String key, Object value) {
        // TODO: ADD TIME TRAVEL DATA
        // Add to timeTravelData map
    }
    
    public Object getTimeTravelData(String key) {
        // TODO: GET TIME TRAVEL DATA
        // Return value from timeTravelData map
    }
    
    public void encryptThoughts(String thoughts) {
        // TODO: ENCRYPT THOUGHTS
        // Simple encryption: reverse string and add "THOUGHT" prefix
    }
    
    public String getEncryptedThoughts() {
        // TODO: RETURN ENCRYPTED THOUGHTS
    }
    
    public String decryptThoughts() {
        // TODO: DECRYPT THOUGHTS
        // Reverse the encryption process
    }
    
    public void setParallelUniverseId(int id) {
        // TODO: SET PARALLEL UNIVERSE ID
        // Only accept positive numbers
    }
    
    public int getParallelUniverseId() {
        // TODO: RETURN PARALLEL UNIVERSE ID
    }
    
    // ABSURD METHOD: Quantum superposition of data
    public String getQuantumData() {
        // TODO: RETURN QUANTUM DATA
        // Return different data based on quantum state
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class PrivateFields {
    public static void main(String[] args) {
        System.out.println("=== Private Fields and Encapsulation Challenge ===");
        
        // TODO: UNCOMMENT AND TEST EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: BankAccount
        /*
        System.out.println("\n--- Testing BankAccount ---");
        BankAccount account = new BankAccount("ACC123", 1000.0, "John Doe");
        System.out.println("Account: " + account.getAccountNumber());
        System.out.println("Balance: " + account.getBalance());
        
        account.deposit(500.0);
        System.out.println("After deposit: " + account.getBalance());
        
        boolean withdrawn = account.withdraw(200.0);
        System.out.println("Withdrawal successful: " + withdrawn);
        System.out.println("Final balance: " + account.getBalance());
        */
        
        // Test Exercise 2: Student
        /*
        System.out.println("\n--- Testing Student ---");
        Student student = new Student("STU001", "Alice Smith", 20);
        student.addGrade("Math", 95.5);
        student.addGrade("Science", 88.0);
        
        System.out.println("Student: " + student.getName());
        System.out.println("Average grade: " + student.getAverageGrade());
        
        student.addSecretNote("I love Java programming!");
        System.out.println("Secret notes: " + student.getSecretNotes());
        */
        
        // Test Exercise 3: SecretAgent
        /*
        System.out.println("\n--- Testing SecretAgent ---");
        SecretAgent agent = new SecretAgent("James Bond", "007", 5);
        agent.addMission("Save the world");
        agent.goUndercover();
        
        System.out.println("Agent: " + agent.getCodeName());
        System.out.println("Undercover: " + agent.isUndercover());
        System.out.println("Missions: " + agent.getMissions());
        
        agent.encryptData("Top secret information");
        System.out.println("Encrypted: " + agent.getEncryptedData());
        System.out.println("Decrypted: " + agent.decryptData());
        */
        
        // Test Exercise 4: PolymorphicShape
        /*
        System.out.println("\n--- Testing PolymorphicShape ---");
        Circle circle = new Circle(5.0, "Red");
        Rectangle rectangle = new Rectangle(4.0, 6.0, "Blue");
        
        Shape[] shapes = {circle, rectangle};
        for (Shape shape : shapes) {
            System.out.println("Shape: " + shape.getShapeType());
            System.out.println("Area: " + shape.getArea());
            System.out.println("Perimeter: " + shape.getPerimeter());
        }
        
        circle.hide();
        System.out.println("Circle visible: " + circle.isVisible());
        */
        
        // Test Exercise 5: AbsurdEncapsulation
        /*
        System.out.println("\n--- Testing AbsurdEncapsulation ---");
        AbsurdEncapsulation absurd = new AbsurdEncapsulation();
        absurd.setSecretNumber(1009); // Prime number > 1000
        absurd.addHiddenMessage("This is a secret message");
        absurd.becomeInvisible();
        absurd.setQuantumState("superposition");
        
        System.out.println("Invisible: " + absurd.isInvisible());
        System.out.println("Quantum state: " + absurd.getQuantumState());
        System.out.println("Quantum data: " + absurd.getQuantumData());
        
        absurd.encryptThoughts("I am thinking about encapsulation");
        System.out.println("Encrypted thoughts: " + absurd.getEncryptedThoughts());
        System.out.println("Decrypted thoughts: " + absurd.decryptThoughts());
        */
        
        System.out.println("\n=== All private fields exercises completed! ===");
    }
}

// ===== IMPLEMENTATION HINTS =====

/*
 * HINT 1: Private Fields Declaration
 * - Use 'private' keyword for all fields that should be hidden
 * - Initialize fields in constructor
 * - Use appropriate data types for each field
 * - Consider using final for fields that shouldn't change
 */

/*
 * HINT 2: Constructor Implementation
 * - Initialize all private fields
 * - Add validation for input parameters
 * - Use 'this' keyword to distinguish between parameters and fields
 * - Consider using builder pattern for complex objects
 */

/*
 * HINT 3: Public Methods for Controlled Access
 * - Create getters for read-only access
 * - Create setters with validation
 * - Return copies of collections to prevent external modification
 * - Add business logic validation in setters
 */

/*
 * HINT 4: Integration with Previous Concepts
 * - Use interfaces to define contracts
 * - Implement polymorphism through inheritance
 * - Use encapsulation to hide implementation details
 * - Combine multiple concepts for complex scenarios
 */

/*
 * HINT 5: Absurd Encapsulation
 * - Think outside the box for absurd scenarios
 * - Use random numbers for "quantum" behavior
 * - Implement "impossible" validations
 * - Create methods that behave unpredictably
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Quantum Encapsulation
 * 
 * Create a class where the state of private fields changes
 * based on "quantum" events (random numbers, time, etc.).
 */

/*
 * ADVANCED CHALLENGE 2: Time-Traveling Data
 * 
 * Implement a system where private fields can "travel back in time"
 * by maintaining a history of all changes and allowing rollback.
 */

/*
 * ADVANCED CHALLENGE 3: Parallel Universe Objects
 * 
 * Create objects that can exist in multiple "parallel universes"
 * with different private field values simultaneously.
 */
