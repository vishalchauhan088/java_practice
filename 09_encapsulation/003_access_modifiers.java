/*
 * TASK: Access Modifiers - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand public, private, protected, and package-private access
 * - Practice proper encapsulation with access modifiers
 * - Implement inheritance with protected access
 * - Create package structure and access control
 * - Build absurd access modifier scenarios
 * 
 * EXERCISES TO COMPLETE:
 * 1. Create a BankAccount hierarchy with different access levels
 * 2. Implement a Vehicle system with protected inheritance
 * 3. Build a PackageAccessDemo with package-private access
 * 4. Create a PolymorphicAccess class using interfaces and access modifiers
 * 5. Implement an AbsurdAccessModifiers class with extreme access control
 * 
 * HINT: Access modifiers control visibility and accessibility of members!
 */

import java.util.*;

// ===== EXERCISE 1: BankAccount Hierarchy with Access Modifiers =====
// TASK: Create a BankAccount hierarchy with different access levels

class BankAccount {
    // TODO: DECLARE FIELDS WITH DIFFERENT ACCESS MODIFIERS
    // HINT: Use appropriate access modifiers for each field
    // You need fields for:
    // - accountNumber (private String)
    // - balance (protected double)
    // - ownerName (public String)
    // - isActive (package-private boolean)
    // - transactionHistory (private List<String>)
    // - bankCode (public static final String)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields and validate input
    
    // TODO: IMPLEMENT METHODS WITH DIFFERENT ACCESS MODIFIERS
    
    // Public methods (accessible everywhere)
    public String getAccountNumber() {
        // TODO: RETURN ACCOUNT NUMBER
    }
    
    public double getBalance() {
        // TODO: RETURN BALANCE
    }
    
    public String getOwnerName() {
        // TODO: RETURN OWNER NAME
    }
    
    public boolean isActive() {
        // TODO: RETURN ACTIVE STATUS
    }
    
    public void deposit(double amount) {
        // TODO: IMPLEMENT DEPOSIT
        // Check if amount is positive and account is active
        // Update balance and add transaction to history
    }
    
    public boolean withdraw(double amount) {
        // TODO: IMPLEMENT WITHDRAWAL
        // Check if amount is positive, account is active, and sufficient balance
        // Update balance and add transaction to history
        // Return true if successful, false otherwise
    }
    
    // Protected methods (accessible in same package and subclasses)
    protected void addTransaction(String transaction) {
        // TODO: ADD TRANSACTION TO HISTORY
        // Add transaction to transactionHistory list
    }
    
    protected boolean hasSufficientBalance(double amount) {
        // TODO: CHECK IF SUFFICIENT BALANCE
        // Return true if balance >= amount
    }
    
    protected void setBalance(double newBalance) {
        // TODO: SET BALANCE
        // Update balance field
    }
    
    // Package-private methods (accessible only in same package)
    void deactivateAccount() {
        // TODO: DEACTIVATE ACCOUNT
        // Set isActive to false and add deactivation to history
    }
    
    void activateAccount() {
        // TODO: ACTIVATE ACCOUNT
        // Set isActive to true and add activation to history
    }
    
    // Private methods (accessible only within this class)
    private boolean isValidAmount(double amount) {
        // TODO: VALIDATE AMOUNT
        // Return true if amount is positive
    }
    
    private void logTransaction(String type, double amount) {
        // TODO: LOG TRANSACTION
        // Create transaction string and add to history
    }
    
    // Public static method
    public static String getBankCode() {
        // TODO: RETURN BANK CODE
    }
}

class SavingsAccount extends BankAccount {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for fields specific to savings account
    // You need fields for:
    // - interestRate (private double)
    // - minimumBalance (private double)
    // - lastInterestDate (private long)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor and initialize savings-specific fields
    
    // TODO: IMPLEMENT SAVINGS-SPECIFIC METHODS
    
    // Public methods
    public double getInterestRate() {
        // TODO: RETURN INTEREST RATE
    }
    
    public void setInterestRate(double rate) {
        // TODO: SET INTEREST RATE WITH VALIDATION
        // Check if rate is between 0.0 and 0.1 (10%)
    }
    
    public double getMinimumBalance() {
        // TODO: RETURN MINIMUM BALANCE
    }
    
    public void setMinimumBalance(double minBalance) {
        // TODO: SET MINIMUM BALANCE WITH VALIDATION
        // Check if minBalance is positive
    }
    
    public void addInterest() {
        // TODO: ADD INTEREST TO BALANCE
        // Calculate interest and add to balance
        // Use protected setBalance method from parent
        // Update lastInterestDate
    }
    
    // Override parent methods
    @Override
    public boolean withdraw(double amount) {
        // TODO: OVERRIDE WITHDRAWAL WITH MINIMUM BALANCE CHECK
        // Check if withdrawal would leave balance below minimum
        // Call parent withdraw method if valid
    }
    
    // Protected methods (accessible to subclasses)
    protected double calculateInterest() {
        // TODO: CALCULATE INTEREST
        // Return balance * interestRate
    }
    
    protected boolean canAddInterest() {
        // TODO: CHECK IF CAN ADD INTEREST
        // Return true if enough time has passed since last interest
    }
    
    // Private methods
    private void updateLastInterestDate() {
        // TODO: UPDATE LAST INTEREST DATE
        // Set lastInterestDate to current time
    }
}

class CheckingAccount extends BankAccount {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for fields specific to checking account
    // You need fields for:
    // - overdraftLimit (private double)
    // - monthlyFee (private double)
    // - checkNumber (private int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor and initialize checking-specific fields
    
    // TODO: IMPLEMENT CHECKING-SPECIFIC METHODS
    
    // Public methods
    public double getOverdraftLimit() {
        // TODO: RETURN OVERDRAFT LIMIT
    }
    
    public void setOverdraftLimit(double limit) {
        // TODO: SET OVERDRAFT LIMIT WITH VALIDATION
        // Check if limit is positive
    }
    
    public double getMonthlyFee() {
        // TODO: RETURN MONTHLY FEE
    }
    
    public void setMonthlyFee(double fee) {
        // TODO: SET MONTHLY FEE WITH VALIDATION
        // Check if fee is non-negative
    }
    
    public int getNextCheckNumber() {
        // TODO: RETURN NEXT CHECK NUMBER AND INCREMENT
        // Return current checkNumber and increment it
    }
    
    public void writeCheck(double amount) {
        // TODO: WRITE CHECK
        // Withdraw amount and add check transaction to history
    }
    
    public void deductMonthlyFee() {
        // TODO: DEDUCT MONTHLY FEE
        // Withdraw monthly fee from balance
    }
    
    // Override parent methods
    @Override
    public boolean withdraw(double amount) {
        // TODO: OVERRIDE WITHDRAWAL WITH OVERDRAFT SUPPORT
        // Allow withdrawal up to overdraft limit
        // Call parent withdraw method if within limit
    }
    
    // Protected methods
    protected boolean isWithinOverdraftLimit(double amount) {
        // TODO: CHECK IF WITHIN OVERDRAFT LIMIT
        // Return true if withdrawal amount is within overdraft limit
    }
    
    // Private methods
    private void incrementCheckNumber() {
        // TODO: INCREMENT CHECK NUMBER
        // Add 1 to checkNumber
    }
}

// ===== EXERCISE 2: Vehicle System with Protected Inheritance =====
// TASK: Create a Vehicle hierarchy with protected access

abstract class Vehicle {
    // TODO: DECLARE PROTECTED FIELDS
    // HINT: Use protected for fields that subclasses need to access
    // You need fields for:
    // - make (protected String)
    // - model (protected String)
    // - year (protected int)
    // - engineSize (protected double)
    // - isRunning (protected boolean)
    // - fuelLevel (protected double)
    // - maxFuelCapacity (protected double)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all protected fields
    
    // TODO: IMPLEMENT ABSTRACT AND CONCRETE METHODS
    
    // Abstract methods (must be implemented by subclasses)
    public abstract void startEngine();
    public abstract void stopEngine();
    public abstract void accelerate();
    public abstract void brake();
    
    // Public methods
    public String getMake() {
        // TODO: RETURN MAKE
    }
    
    public String getModel() {
        // TODO: RETURN MODEL
    }
    
    public int getYear() {
        // TODO: RETURN YEAR
    }
    
    public double getEngineSize() {
        // TODO: RETURN ENGINE SIZE
    }
    
    public boolean isRunning() {
        // TODO: RETURN RUNNING STATUS
    }
    
    public double getFuelLevel() {
        // TODO: RETURN FUEL LEVEL
    }
    
    public double getMaxFuelCapacity() {
        // TODO: RETURN MAX FUEL CAPACITY
    }
    
    public void refuel(double amount) {
        // TODO: REFUEL VEHICLE
        // Add fuel up to max capacity
    }
    
    // Protected methods (accessible to subclasses)
    protected void setRunning(boolean running) {
        // TODO: SET RUNNING STATUS
    }
    
    protected void setFuelLevel(double level) {
        // TODO: SET FUEL LEVEL WITH VALIDATION
        // Check if level is between 0 and maxFuelCapacity
    }
    
    protected boolean hasFuel() {
        // TODO: CHECK IF HAS FUEL
        // Return true if fuelLevel > 0
    }
    
    protected void consumeFuel(double amount) {
        // TODO: CONSUME FUEL
        // Reduce fuel level by amount
    }
    
    // Package-private methods
    void displayInfo() {
        // TODO: DISPLAY VEHICLE INFO
        // Print make, model, year, and running status
    }
}

class Car extends Vehicle {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for car-specific fields
    // You need fields for:
    // - numDoors (private int)
    // - transmissionType (private String)
    // - currentGear (private int)
    // - maxGears (private int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor and initialize car-specific fields
    
    // TODO: IMPLEMENT CAR-SPECIFIC METHODS
    
    // Public methods
    public int getNumDoors() {
        // TODO: RETURN NUMBER OF DOORS
    }
    
    public String getTransmissionType() {
        // TODO: RETURN TRANSMISSION TYPE
    }
    
    public int getCurrentGear() {
        // TODO: RETURN CURRENT GEAR
    }
    
    public void shiftGear(int gear) {
        // TODO: SHIFT GEAR WITH VALIDATION
        // Check if gear is between 1 and maxGears
        // Only allow shifting if car is running
    }
    
    // Override abstract methods
    @Override
    public void startEngine() {
        // TODO: START CAR ENGINE
        // Check if has fuel, set running to true
        // Use protected setRunning method
    }
    
    @Override
    public void stopEngine() {
        // TODO: STOP CAR ENGINE
        // Set running to false and reset gear to neutral
        // Use protected setRunning method
    }
    
    @Override
    public void accelerate() {
        // TODO: ACCELERATE CAR
        // Check if running and has fuel
        // Consume fuel and shift to higher gear if possible
    }
    
    @Override
    public void brake() {
        // TODO: BRAKE CAR
        // Shift to lower gear if possible
    }
    
    // Protected methods
    protected void setCurrentGear(int gear) {
        // TODO: SET CURRENT GEAR
        // Check if gear is valid
    }
    
    // Private methods
    private boolean isValidGear(int gear) {
        // TODO: VALIDATE GEAR
        // Return true if gear is between 1 and maxGears
    }
}

class Motorcycle extends Vehicle {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for motorcycle-specific fields
    // You need fields for:
    // - hasSidecar (private boolean)
    // - engineType (private String)
    // - currentSpeed (private double)
    // - maxSpeed (private double)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Call super constructor and initialize motorcycle-specific fields
    
    // TODO: IMPLEMENT MOTORCYCLE-SPECIFIC METHODS
    
    // Public methods
    public boolean hasSidecar() {
        // TODO: RETURN SIDECAR STATUS
    }
    
    public String getEngineType() {
        // TODO: RETURN ENGINE TYPE
    }
    
    public double getCurrentSpeed() {
        // TODO: RETURN CURRENT SPEED
    }
    
    public double getMaxSpeed() {
        // TODO: RETURN MAX SPEED
    }
    
    public void attachSidecar() {
        // TODO: ATTACH SIDECAR
        // Set hasSidecar to true
    }
    
    public void detachSidecar() {
        // TODO: DETACH SIDECAR
        // Set hasSidecar to false
    }
    
    // Override abstract methods
    @Override
    public void startEngine() {
        // TODO: START MOTORCYCLE ENGINE
        // Check if has fuel, set running to true
        // Use protected setRunning method
    }
    
    @Override
    public void stopEngine() {
        // TODO: STOP MOTORCYCLE ENGINE
        // Set running to false and reset speed to 0
        // Use protected setRunning method
    }
    
    @Override
    public void accelerate() {
        // TODO: ACCELERATE MOTORCYCLE
        // Check if running and has fuel
        // Increase speed up to maxSpeed
        // Consume fuel
    }
    
    @Override
    public void brake() {
        // TODO: BRAKE MOTORCYCLE
        // Decrease speed to 0
    }
    
    // Protected methods
    protected void setCurrentSpeed(double speed) {
        // TODO: SET CURRENT SPEED WITH VALIDATION
        // Check if speed is between 0 and maxSpeed
    }
    
    // Private methods
    private boolean isValidSpeed(double speed) {
        // TODO: VALIDATE SPEED
        // Return true if speed is between 0 and maxSpeed
    }
}

// ===== EXERCISE 3: PackageAccessDemo with Package-Private Access =====
// TASK: Create classes with package-private access

class PackageAccessDemo {
    // TODO: DECLARE FIELDS WITH PACKAGE-PRIVATE ACCESS
    // HINT: Use package-private (no modifier) for fields
    // You need fields for:
    // - packageData (package-private String)
    // - internalCounter (package-private int)
    // - sharedResources (package-private List<String>)
    // - isInitialized (package-private boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all package-private fields
    
    // TODO: IMPLEMENT PACKAGE-PRIVATE METHODS
    
    // Package-private methods (accessible only in same package)
    void initialize() {
        // TODO: INITIALIZE PACKAGE DATA
        // Set isInitialized to true
        // Add initialization message to sharedResources
    }
    
    void addSharedResource(String resource) {
        // TODO: ADD SHARED RESOURCE
        // Add resource to sharedResources list
    }
    
    void incrementCounter() {
        // TODO: INCREMENT INTERNAL COUNTER
        // Add 1 to internalCounter
    }
    
    void setPackageData(String data) {
        // TODO: SET PACKAGE DATA
        // Update packageData field
    }
    
    // Public methods (accessible everywhere)
    public String getPackageData() {
        // TODO: RETURN PACKAGE DATA
    }
    
    public int getInternalCounter() {
        // TODO: RETURN INTERNAL COUNTER
    }
    
    public List<String> getSharedResources() {
        // TODO: RETURN COPY OF SHARED RESOURCES
    }
    
    public boolean isInitialized() {
        // TODO: RETURN INITIALIZATION STATUS
    }
    
    // Private methods (accessible only within this class)
    private void validateData(String data) {
        // TODO: VALIDATE DATA
        // Check if data is not null and not empty
    }
}

class PackageHelper {
    // TODO: DECLARE PACKAGE-PRIVATE FIELDS
    // HINT: Use package-private for fields that should be shared within package
    // You need fields for:
    // - helperData (package-private String)
    // - helperCount (package-private int)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize package-private fields
    
    // TODO: IMPLEMENT PACKAGE-PRIVATE METHODS
    
    void processPackageData(PackageAccessDemo demo) {
        // TODO: PROCESS PACKAGE DATA
        // Access package-private methods of PackageAccessDemo
        // Increment counter and add helper data
    }
    
    void shareData(String data) {
        // TODO: SHARE DATA
        // Update helperData field
    }
    
    // Public methods
    public String getHelperData() {
        // TODO: RETURN HELPER DATA
    }
    
    public int getHelperCount() {
        // TODO: RETURN HELPER COUNT
    }
}

// ===== EXERCISE 4: PolymorphicAccess with Interfaces =====
// TASK: Integrate interfaces and polymorphism with access modifiers

interface Accessible {
    String getAccessLevel();
    boolean canAccess(String resource);
    void setAccessLevel(String level);
}

class SecureObject implements Accessible {
    // TODO: DECLARE PRIVATE FIELDS
    // HINT: Use private for security-sensitive fields
    // You need fields for:
    // - accessLevel (private String)
    // - allowedResources (private Set<String>)
    // - isLocked (private boolean)
    // - accessHistory (private List<String>)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all private fields
    
    // TODO: IMPLEMENT INTERFACE METHODS
    
    @Override
    public String getAccessLevel() {
        // TODO: RETURN ACCESS LEVEL
    }
    
    @Override
    public boolean canAccess(String resource) {
        // TODO: CHECK IF CAN ACCESS RESOURCE
        // Return true if resource is in allowedResources and not locked
    }
    
    @Override
    public void setAccessLevel(String level) {
        // TODO: SET ACCESS LEVEL WITH VALIDATION
        // Check if level is valid ("public", "protected", "private", "package")
    }
    
    // TODO: IMPLEMENT ADDITIONAL METHODS
    
    // Public methods
    public boolean isLocked() {
        // TODO: RETURN LOCKED STATUS
    }
    
    public void lock() {
        // TODO: LOCK OBJECT
        // Set isLocked to true and add to access history
    }
    
    public void unlock() {
        // TODO: UNLOCK OBJECT
        // Set isLocked to false and add to access history
    }
    
    public void addAllowedResource(String resource) {
        // TODO: ADD ALLOWED RESOURCE
        // Add resource to allowedResources set
    }
    
    public Set<String> getAllowedResources() {
        // TODO: RETURN COPY OF ALLOWED RESOURCES
    }
    
    public List<String> getAccessHistory() {
        // TODO: RETURN COPY OF ACCESS HISTORY
    }
    
    // Protected methods
    protected void logAccess(String action) {
        // TODO: LOG ACCESS ACTION
        // Add action to access history
    }
    
    // Private methods
    private boolean isValidAccessLevel(String level) {
        // TODO: VALIDATE ACCESS LEVEL
        // Return true if level is valid
    }
}

// ===== EXERCISE 5: AbsurdAccessModifiers with Extreme Access Control =====
// TASK: Create an absurd class with extreme access control

class AbsurdAccessModifiers {
    // TODO: DECLARE FIELDS WITH ABSURD ACCESS MODIFIERS
    // HINT: Use different access modifiers for absurd scenarios
    // You need fields for:
    // - quantumState (private String)
    // - parallelData (protected Object)
    // - temporalInfo (package-private long)
    // - realityLevel (public int)
    // - absurdityFactor (private double)
    // - chaosData (protected Map<String, Object>)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields with absurd values
    
    // TODO: IMPLEMENT ABSURD METHODS WITH DIFFERENT ACCESS LEVELS
    
    // Public methods (accessible everywhere)
    public int getRealityLevel() {
        // TODO: RETURN REALITY LEVEL
    }
    
    public void setRealityLevel(int level) {
        // TODO: SET REALITY LEVEL WITH ABSURD VALIDATION
        // Only accept levels that are prime numbers
    }
    
    public boolean isRealityStable() {
        // TODO: RETURN TRUE IF REALITY LEVEL > 10
    }
    
    // Protected methods (accessible in same package and subclasses)
    protected Object getParallelData() {
        // TODO: RETURN PARALLEL DATA
        // But only if quantum state is "entangled"
    }
    
    protected void setParallelData(Object data) {
        // TODO: SET PARALLEL DATA
        // Only accept data if it's not null
    }
    
    protected Map<String, Object> getChaosData() {
        // TODO: RETURN COPY OF CHAOS DATA
        // But only if chaos is controlled (map size is even)
    }
    
    protected void addChaosData(String key, Object value) {
        // TODO: ADD CHAOS DATA
        // Only add if key contains "chaos"
    }
    
    // Package-private methods (accessible only in same package)
    long getTemporalInfo() {
        // TODO: RETURN TEMPORAL INFO
        // But only if time is dilated (current time is even)
    }
    
    void setTemporalInfo(long info) {
        // TODO: SET TEMPORAL INFO
        // Only accept positive values
    }
    
    void timeTravel() {
        // TODO: TIME TRAVEL
        // Update temporalInfo and add to chaos data
    }
    
    // Private methods (accessible only within this class)
    private String getQuantumState() {
        // TODO: RETURN QUANTUM STATE
    }
    
    private void setQuantumState(String state) {
        // TODO: SET QUANTUM STATE WITH VALIDATION
        // Only accept "superposition", "entangled", "collapsed"
    }
    
    private double getAbsurdityFactor() {
        // TODO: RETURN ABSURDITY FACTOR
        // But only if it's greater than infinity (always true)
    }
    
    private void setAbsurdityFactor(double factor) {
        // TODO: SET ABSURDITY FACTOR
        // Only accept transcendental numbers (use PI)
    }
    
    // Absurd computed methods
    public boolean canAccessQuantumData() {
        // TODO: RETURN TRUE IF QUANTUM STATE IS "STABLE"
    }
    
    public boolean isInParadox() {
        // TODO: RETURN TRUE IF REALITY LEVEL IS NEGATIVE
    }
    
    public String getAccessStatus() {
        // TODO: RETURN ACCESS STATUS
        // "Normal" if reality stable, "Absurd" otherwise
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class AccessModifiers {
    public static void main(String[] args) {
        System.out.println("=== Access Modifiers Challenge ===");
        
        // TODO: UNCOMMENT AND TEST EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: BankAccount Hierarchy
        /*
        System.out.println("\n--- Testing BankAccount Hierarchy ---");
        SavingsAccount savings = new SavingsAccount("SAV001", 1000.0, "Alice", 0.05);
        CheckingAccount checking = new CheckingAccount("CHK001", 500.0, "Bob", 100.0);
        
        savings.deposit(500.0);
        savings.addInterest();
        System.out.println("Savings balance: " + savings.getBalance());
        
        checking.writeCheck(200.0);
        System.out.println("Checking balance: " + checking.getBalance());
        System.out.println("Next check number: " + checking.getNextCheckNumber());
        */
        
        // Test Exercise 2: Vehicle System
        /*
        System.out.println("\n--- Testing Vehicle System ---");
        Car car = new Car("Toyota", "Camry", 2023, 2.5, 4, "Automatic");
        Motorcycle bike = new Motorcycle("Honda", "CBR", 2023, 1.0, "Sport");
        
        car.startEngine();
        car.accelerate();
        car.shiftGear(2);
        System.out.println("Car running: " + car.isRunning() + ", Gear: " + car.getCurrentGear());
        
        bike.startEngine();
        bike.accelerate();
        System.out.println("Bike running: " + bike.isRunning() + ", Speed: " + bike.getCurrentSpeed());
        */
        
        // Test Exercise 3: PackageAccessDemo
        /*
        System.out.println("\n--- Testing PackageAccessDemo ---");
        PackageAccessDemo demo = new PackageAccessDemo();
        PackageHelper helper = new PackageHelper();
        
        demo.initialize();
        demo.addSharedResource("Resource 1");
        helper.processPackageData(demo);
        
        System.out.println("Demo initialized: " + demo.isInitialized());
        System.out.println("Demo counter: " + demo.getInternalCounter());
        System.out.println("Shared resources: " + demo.getSharedResources());
        */
        
        // Test Exercise 4: PolymorphicAccess
        /*
        System.out.println("\n--- Testing PolymorphicAccess ---");
        SecureObject secure = new SecureObject("private");
        secure.addAllowedResource("file1.txt");
        secure.addAllowedResource("file2.txt");
        
        Accessible accessible = secure; // Polymorphism
        System.out.println("Access level: " + accessible.getAccessLevel());
        System.out.println("Can access file1.txt: " + accessible.canAccess("file1.txt"));
        System.out.println("Can access file3.txt: " + accessible.canAccess("file3.txt"));
        
        secure.lock();
        System.out.println("Is locked: " + secure.isLocked());
        System.out.println("Access history: " + secure.getAccessHistory());
        */
        
        // Test Exercise 5: AbsurdAccessModifiers
        /*
        System.out.println("\n--- Testing AbsurdAccessModifiers ---");
        AbsurdAccessModifiers absurd = new AbsurdAccessModifiers();
        absurd.setRealityLevel(13); // Prime number
        absurd.addChaosData("chaos_key", "chaos_value");
        absurd.timeTravel();
        
        System.out.println("Reality level: " + absurd.getRealityLevel());
        System.out.println("Reality stable: " + absurd.isRealityStable());
        System.out.println("Can access quantum data: " + absurd.canAccessQuantumData());
        System.out.println("Access status: " + absurd.getAccessStatus());
        */
        
        System.out.println("\n=== All access modifiers exercises completed! ===");
    }
}

// ===== IMPLEMENTATION HINTS =====

/*
 * HINT 1: Access Modifier Rules
 * - public: accessible everywhere
 * - protected: accessible in same package and subclasses
 * - package-private (no modifier): accessible only in same package
 * - private: accessible only within the same class
 */

/*
 * HINT 2: Inheritance and Access
 * - Subclasses can access protected members of parent class
 * - Subclasses cannot access private members of parent class
 * - Public members are always accessible
 */

/*
 * HINT 3: Package Structure
 * - Classes in the same package can access package-private members
 * - Use package-private for internal implementation details
 * - Use public for API that should be accessible to other packages
 */

/*
 * HINT 4: Integration with Previous Concepts
 * - Use interfaces to define public contracts
 * - Use inheritance with protected access for shared functionality
 * - Use encapsulation with private fields and public methods
 * - Combine multiple access levels for complex scenarios
 */

/*
 * HINT 5: Absurd Access Modifiers
 * - Think outside the box for absurd scenarios
 * - Use different access levels for "quantum" behavior
 * - Implement "impossible" access patterns
 * - Create methods that behave unpredictably based on access level
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Quantum Access Control
 * 
 * Create access modifiers that behave differently based on
 * "quantum" events (random numbers, time, etc.).
 */

/*
 * ADVANCED CHALLENGE 2: Time-Traveling Access
 * 
 * Implement access control that can "travel back in time"
 * by maintaining a history of all access and allowing rollback.
 */

/*
 * ADVANCED CHALLENGE 3: Parallel Universe Access
 * 
 * Create access control that can exist in multiple "parallel universes"
 * with different access behavior simultaneously.
 */
