/*
 * TASK: Immutability Demo - Implementation Challenge
 * 
 * LEARNING OBJECTIVES:
 * - Understand immutability principles and benefits
 * - Implement immutable classes with final fields
 * - Practice defensive copying for collections
 * - Create immutable objects with builder pattern
 * - Build absurd immutable scenarios
 * 
 * EXERCISES TO COMPLETE:
 * 1. Create an immutable Person class with final fields
 * 2. Implement an immutable BankAccount with defensive copying
 * 3. Build an immutable Configuration class with builder pattern
 * 4. Create an immutable TimeMachine with absurd behavior
 * 5. Implement an AbsurdImmutable class with extreme immutability
 * 
 * HINT: Immutable objects cannot be changed after creation!
 */

import java.util.*;

// ===== EXERCISE 1: Immutable Person Class =====
// TASK: Create an immutable Person class with final fields

final class ImmutablePerson {
    // TODO: DECLARE FINAL FIELDS
    // HINT: Use final keyword for all fields to make them immutable
    // You need fields for:
    // - firstName (final String)
    // - lastName (final String)
    // - birthDate (final long)
    // - email (final String)
    // - phoneNumber (final String)
    // - address (final String)
    // - hobbies (final List<String>)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all final fields in constructor
    // Make defensive copies of collections
    
    // TODO: IMPLEMENT GETTERS ONLY (NO SETTERS)
    
    public String getFirstName() {
        // TODO: RETURN FIRST NAME
    }
    
    public String getLastName() {
        // TODO: RETURN LAST NAME
    }
    
    public String getFullName() {
        // TODO: RETURN FULL NAME
        // Combine firstName and lastName
    }
    
    public long getBirthDate() {
        // TODO: RETURN BIRTH DATE
    }
    
    public int getAge() {
        // TODO: CALCULATE AND RETURN AGE
        // Calculate age based on birthDate and current time
    }
    
    public String getEmail() {
        // TODO: RETURN EMAIL
    }
    
    public String getPhoneNumber() {
        // TODO: RETURN PHONE NUMBER
    }
    
    public String getAddress() {
        // TODO: RETURN ADDRESS
    }
    
    public List<String> getHobbies() {
        // TODO: RETURN DEFENSIVE COPY OF HOBBIES
        // Return a new list to prevent external modification
    }
    
    // TODO: IMPLEMENT UTILITY METHODS
    
    public boolean hasHobby(String hobby) {
        // TODO: CHECK IF PERSON HAS HOBBY
        // Return true if hobby is in hobbies list
    }
    
    public int getHobbyCount() {
        // TODO: RETURN NUMBER OF HOBBIES
    }
    
    public boolean isAdult() {
        // TODO: RETURN TRUE IF PERSON IS ADULT (AGE >= 18)
    }
    
    public boolean isSenior() {
        // TODO: RETURN TRUE IF PERSON IS SENIOR (AGE >= 65)
    }
    
    // TODO: IMPLEMENT EQUALS AND HASHCODE
    @Override
    public boolean equals(Object obj) {
        // TODO: IMPLEMENT EQUALS METHOD
        // Compare all fields for equality
    }
    
    @Override
    public int hashCode() {
        // TODO: IMPLEMENT HASHCODE METHOD
        // Generate hash code based on all fields
    }
    
    @Override
    public String toString() {
        // TODO: IMPLEMENT TOSTRING METHOD
        // Return string representation of person
    }
}

// ===== EXERCISE 2: Immutable BankAccount with Defensive Copying =====
// TASK: Create an immutable BankAccount class

final class ImmutableBankAccount {
    // TODO: DECLARE FINAL FIELDS
    // HINT: Use final keyword for all fields
    // You need fields for:
    // - accountNumber (final String)
    // - balance (final double)
    // - ownerName (final String)
    // - accountType (final String)
    // - creationDate (final long)
    // - transactionHistory (final List<String>)
    // - isActive (final boolean)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all final fields and make defensive copies
    
    // TODO: IMPLEMENT GETTERS ONLY
    
    public String getAccountNumber() {
        // TODO: RETURN ACCOUNT NUMBER
    }
    
    public double getBalance() {
        // TODO: RETURN BALANCE
    }
    
    public String getOwnerName() {
        // TODO: RETURN OWNER NAME
    }
    
    public String getAccountType() {
        // TODO: RETURN ACCOUNT TYPE
    }
    
    public long getCreationDate() {
        // TODO: RETURN CREATION DATE
    }
    
    public List<String> getTransactionHistory() {
        // TODO: RETURN DEFENSIVE COPY OF TRANSACTION HISTORY
    }
    
    public boolean isActive() {
        // TODO: RETURN ACTIVE STATUS
    }
    
    // TODO: IMPLEMENT IMMUTABLE OPERATIONS
    
    public ImmutableBankAccount deposit(double amount) {
        // TODO: CREATE NEW ACCOUNT WITH DEPOSIT
        // Validate amount is positive
        // Create new account with updated balance and transaction history
        // Return new immutable account
    }
    
    public ImmutableBankAccount withdraw(double amount) {
        // TODO: CREATE NEW ACCOUNT WITH WITHDRAWAL
        // Validate amount is positive and sufficient balance
        // Create new account with updated balance and transaction history
        // Return new immutable account
    }
    
    public ImmutableBankAccount deactivate() {
        // TODO: CREATE NEW DEACTIVATED ACCOUNT
        // Create new account with isActive = false
        // Add deactivation to transaction history
        // Return new immutable account
    }
    
    public ImmutableBankAccount activate() {
        // TODO: CREATE NEW ACTIVATED ACCOUNT
        // Create new account with isActive = true
        // Add activation to transaction history
        // Return new immutable account
    }
    
    // TODO: IMPLEMENT UTILITY METHODS
    
    public boolean hasSufficientBalance(double amount) {
        // TODO: CHECK IF SUFFICIENT BALANCE
        // Return true if balance >= amount
    }
    
    public int getTransactionCount() {
        // TODO: RETURN NUMBER OF TRANSACTIONS
    }
    
    public boolean isOverdrawn() {
        // TODO: RETURN TRUE IF BALANCE IS NEGATIVE
    }
    
    public String getAccountStatus() {
        // TODO: RETURN ACCOUNT STATUS STRING
        // "Active" if active, "Inactive" if not active
    }
    
    @Override
    public boolean equals(Object obj) {
        // TODO: IMPLEMENT EQUALS METHOD
    }
    
    @Override
    public int hashCode() {
        // TODO: IMPLEMENT HASHCODE METHOD
    }
    
    @Override
    public String toString() {
        // TODO: IMPLEMENT TOSTRING METHOD
    }
}

// ===== EXERCISE 3: Immutable Configuration with Builder Pattern =====
// TASK: Create an immutable Configuration class with builder pattern

final class ImmutableConfiguration {
    // TODO: DECLARE FINAL FIELDS
    // HINT: Use final keyword for all fields
    // You need fields for:
    // - databaseUrl (final String)
    // - port (final int)
    // - timeout (final int)
    // - maxConnections (final int)
    // - isDebug (final boolean)
    // - allowedUsers (final Set<String>)
    // - settings (final Map<String, Object>)
    
    // TODO: CREATE PRIVATE CONSTRUCTOR
    // HINT: Make constructor private, use builder to create instances
    
    // TODO: IMPLEMENT GETTERS ONLY
    
    public String getDatabaseUrl() {
        // TODO: RETURN DATABASE URL
    }
    
    public int getPort() {
        // TODO: RETURN PORT
    }
    
    public int getTimeout() {
        // TODO: RETURN TIMEOUT
    }
    
    public int getMaxConnections() {
        // TODO: RETURN MAX CONNECTIONS
    }
    
    public boolean isDebug() {
        // TODO: RETURN DEBUG STATUS
    }
    
    public Set<String> getAllowedUsers() {
        // TODO: RETURN DEFENSIVE COPY OF ALLOWED USERS
    }
    
    public Map<String, Object> getSettings() {
        // TODO: RETURN DEFENSIVE COPY OF SETTINGS
    }
    
    // TODO: IMPLEMENT UTILITY METHODS
    
    public boolean isUserAllowed(String username) {
        // TODO: CHECK IF USER IS ALLOWED
        // Return true if username is in allowedUsers set
    }
    
    public Object getSetting(String key) {
        // TODO: GET SETTING BY KEY
        // Return value from settings map
    }
    
    public boolean hasSetting(String key) {
        // TODO: CHECK IF SETTING EXISTS
        // Return true if key exists in settings map
    }
    
    public int getUserCount() {
        // TODO: RETURN NUMBER OF ALLOWED USERS
    }
    
    public int getSettingCount() {
        // TODO: RETURN NUMBER OF SETTINGS
    }
    
    // TODO: IMPLEMENT BUILDER CLASS
    
    public static class Builder {
        // TODO: DECLARE NON-FINAL FIELDS FOR BUILDER
        // HINT: Use same field names as main class but without final
        
        // TODO: CREATE CONSTRUCTOR WITH DEFAULTS
        // HINT: Initialize fields with default values
        
        // TODO: IMPLEMENT BUILDER METHODS
        
        public Builder databaseUrl(String url) {
            // TODO: SET DATABASE URL
            // Return this for method chaining
        }
        
        public Builder port(int port) {
            // TODO: SET PORT WITH VALIDATION
            // Check if port is between 1 and 65535
            // Return this for method chaining
        }
        
        public Builder timeout(int timeout) {
            // TODO: SET TIMEOUT WITH VALIDATION
            // Check if timeout is positive
            // Return this for method chaining
        }
        
        public Builder maxConnections(int maxConnections) {
            // TODO: SET MAX CONNECTIONS WITH VALIDATION
            // Check if maxConnections is positive
            // Return this for method chaining
        }
        
        public Builder debug(boolean debug) {
            // TODO: SET DEBUG STATUS
            // Return this for method chaining
        }
        
        public Builder allowedUser(String user) {
            // TODO: ADD ALLOWED USER
            // Add user to allowedUsers set
            // Return this for method chaining
        }
        
        public Builder allowedUsers(Set<String> users) {
            // TODO: SET ALLOWED USERS
            // Replace allowedUsers set with provided set
            // Return this for method chaining
        }
        
        public Builder setting(String key, Object value) {
            // TODO: ADD SETTING
            // Add key-value pair to settings map
            // Return this for method chaining
        }
        
        public Builder settings(Map<String, Object> settings) {
            // TODO: SET SETTINGS
            // Replace settings map with provided map
            // Return this for method chaining
        }
        
        public ImmutableConfiguration build() {
            // TODO: BUILD IMMUTABLE CONFIGURATION
            // Create and return new ImmutableConfiguration instance
            // Make defensive copies of collections
        }
    }
    
    // TODO: IMPLEMENT STATIC FACTORY METHOD
    
    public static Builder builder() {
        // TODO: RETURN NEW BUILDER INSTANCE
    }
    
    @Override
    public boolean equals(Object obj) {
        // TODO: IMPLEMENT EQUALS METHOD
    }
    
    @Override
    public int hashCode() {
        // TODO: IMPLEMENT HASHCODE METHOD
    }
    
    @Override
    public String toString() {
        // TODO: IMPLEMENT TOSTRING METHOD
    }
}

// ===== EXERCISE 4: Immutable TimeMachine with Absurd Behavior =====
// TASK: Create an immutable TimeMachine class with absurd behavior

final class ImmutableTimeMachine {
    // TODO: DECLARE FINAL FIELDS
    // HINT: Use final keyword for all fields
    // You need fields for:
    // - currentYear (final int)
    // - destinationYear (final int)
    // - quantumState (final String)
    // - paradoxCount (final int)
    // - timeStream (final List<String>)
    // - isTimeTraveling (final boolean)
    // - temporalAnomalies (final Map<String, Object>)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all final fields with absurd values
    
    // TODO: IMPLEMENT GETTERS ONLY
    
    public int getCurrentYear() {
        // TODO: RETURN CURRENT YEAR
    }
    
    public int getDestinationYear() {
        // TODO: RETURN DESTINATION YEAR
    }
    
    public String getQuantumState() {
        // TODO: RETURN QUANTUM STATE
    }
    
    public int getParadoxCount() {
        // TODO: RETURN PARADOX COUNT
    }
    
    public List<String> getTimeStream() {
        // TODO: RETURN DEFENSIVE COPY OF TIME STREAM
    }
    
    public boolean isTimeTraveling() {
        // TODO: RETURN TIME TRAVEL STATUS
    }
    
    public Map<String, Object> getTemporalAnomalies() {
        // TODO: RETURN DEFENSIVE COPY OF TEMPORAL ANOMALIES
    }
    
    // TODO: IMPLEMENT IMMUTABLE TIME TRAVEL OPERATIONS
    
    public ImmutableTimeMachine travelTo(int year) {
        // TODO: CREATE NEW TIMEMACHINE WITH TRAVEL
        // Validate year is not in the future (absurd rule)
        // Create new time machine with updated current year
        // Add travel event to time stream
        // Increment paradox count if year is before current
        // Return new immutable time machine
    }
    
    public ImmutableTimeMachine setDestination(int year) {
        // TODO: CREATE NEW TIMEMACHINE WITH DESTINATION
        // Validate year is a perfect square (absurd rule)
        // Create new time machine with updated destination
        // Return new immutable time machine
    }
    
    public ImmutableTimeMachine changeQuantumState(String state) {
        // TODO: CREATE NEW TIMEMACHINE WITH QUANTUM STATE
        // Validate state is valid ("superposition", "entangled", "collapsed")
        // Create new time machine with updated quantum state
        // Return new immutable time machine
    }
    
    public ImmutableTimeMachine addTemporalAnomaly(String key, Object value) {
        // TODO: CREATE NEW TIMEMACHINE WITH ANOMALY
        // Create new time machine with added anomaly
        // Return new immutable time machine
    }
    
    // TODO: IMPLEMENT ABSURD UTILITY METHODS
    
    public boolean isInParadox() {
        // TODO: RETURN TRUE IF PARADOX COUNT > 5
    }
    
    public boolean canTimeTravel() {
        // TODO: RETURN TRUE IF QUANTUM STATE IS "STABLE" AND PARADOX COUNT < 3
    }
    
    public String getTemporalStatus() {
        // TODO: RETURN TEMPORAL STATUS
        // "Normal" if paradoxCount = 0, "Unstable" if paradoxCount > 0
    }
    
    public boolean isYearValid(int year) {
        // TODO: CHECK IF YEAR IS VALID
        // Return true if year is not in the future (absurd rule)
    }
    
    public boolean isDestinationValid(int year) {
        // TODO: CHECK IF DESTINATION IS VALID
        // Return true if year is a perfect square (absurd rule)
    }
    
    public int getTimeStreamLength() {
        // TODO: RETURN LENGTH OF TIME STREAM
    }
    
    public int getAnomalyCount() {
        // TODO: RETURN NUMBER OF TEMPORAL ANOMALIES
    }
    
    @Override
    public boolean equals(Object obj) {
        // TODO: IMPLEMENT EQUALS METHOD
    }
    
    @Override
    public int hashCode() {
        // TODO: IMPLEMENT HASHCODE METHOD
    }
    
    @Override
    public String toString() {
        // TODO: IMPLEMENT TOSTRING METHOD
    }
}

// ===== EXERCISE 5: AbsurdImmutable with Extreme Immutability =====
// TASK: Create an absurd immutable class with extreme immutability

final class AbsurdImmutable {
    // TODO: DECLARE FINAL FIELDS
    // HINT: Use final keyword for all fields
    // You need fields for:
    // - magicNumber (final int)
    // - invisibleText (final String)
    // - quantumValue (final double)
    // - parallelSelf (final AbsurdImmutable)
    // - timeDilation (final long)
    // - realityLevel (final int)
    // - absurdityFactor (final double)
    // - chaosData (final Map<String, Object>)
    
    // TODO: CREATE CONSTRUCTOR
    // HINT: Initialize all fields with absurd values
    
    // TODO: IMPLEMENT GETTERS ONLY
    
    public int getMagicNumber() {
        // TODO: RETURN MAGIC NUMBER
        // But only if the current second is a prime number (absurd rule)
    }
    
    public String getInvisibleText() {
        // TODO: RETURN INVISIBLE TEXT
        // But only if the text is actually invisible (contains only spaces)
    }
    
    public double getQuantumValue() {
        // TODO: RETURN QUANTUM VALUE
        // But only if quantumValue is in superposition (random > 0.5)
    }
    
    public AbsurdImmutable getParallelSelf() {
        // TODO: RETURN PARALLEL SELF
        // But only if parallelSelf exists in this universe
    }
    
    public long getTimeDilation() {
        // TODO: RETURN TIME DILATION
        // But only if time is actually dilated (current time is even)
    }
    
    public int getRealityLevel() {
        // TODO: RETURN REALITY LEVEL
        // But only if reality is stable (realityLevel > 0)
    }
    
    public double getAbsurdityFactor() {
        // TODO: RETURN ABSURDITY FACTOR
        // But only if it's greater than infinity (always true)
    }
    
    public Map<String, Object> getChaosData() {
        // TODO: RETURN DEFENSIVE COPY OF CHAOS DATA
        // But only if chaos is controlled (map size is prime)
    }
    
    // TODO: IMPLEMENT ABSURD IMMUTABLE OPERATIONS
    
    public AbsurdImmutable setMagicNumber(int number) {
        // TODO: CREATE NEW INSTANCE WITH MAGIC NUMBER
        // Only accept numbers that are both prime and perfect squares (impossible)
        // Throw exception for invalid numbers
        // Return new immutable instance
    }
    
    public AbsurdImmutable makeInvisible(String text) {
        // TODO: CREATE NEW INSTANCE WITH INVISIBLE TEXT
        // Make text invisible by replacing all characters with spaces
        // Return new immutable instance
    }
    
    public AbsurdImmutable setQuantumValue(double value) {
        // TODO: CREATE NEW INSTANCE WITH QUANTUM VALUE
        // Only accept values that are both positive and negative simultaneously
        // Use absolute value as fallback
        // Return new immutable instance
    }
    
    public AbsurdImmutable createParallelSelf() {
        // TODO: CREATE NEW INSTANCE WITH PARALLEL SELF
        // Create paradox by setting parallelSelf to this instance
        // Return new immutable instance
    }
    
    public AbsurdImmutable setTimeDilation(long dilation) {
        // TODO: CREATE NEW INSTANCE WITH TIME DILATION
        // Only accept values that are powers of 2
        // Return new immutable instance
    }
    
    public AbsurdImmutable setRealityLevel(int level) {
        // TODO: CREATE NEW INSTANCE WITH REALITY LEVEL
        // Only accept levels between 1 and 42 (the answer to everything)
        // Return new immutable instance
    }
    
    public AbsurdImmutable setAbsurdityFactor(double factor) {
        // TODO: CREATE NEW INSTANCE WITH ABSURDITY FACTOR
        // Only accept transcendental numbers (use PI)
        // Return new immutable instance
    }
    
    public AbsurdImmutable addChaosData(String key, Object value) {
        // TODO: CREATE NEW INSTANCE WITH CHAOS DATA
        // Only add if key contains the word "chaos"
        // Return new immutable instance
    }
    
    // TODO: IMPLEMENT ABSURD UTILITY METHODS
    
    public boolean isRealityStable() {
        // TODO: RETURN TRUE IF REALITY LEVEL > 10
    }
    
    public boolean isInParadox() {
        // TODO: RETURN TRUE IF PARALLEL SELF EQUALS THIS OBJECT
    }
    
    public String getAbsurdityStatus() {
        // TODO: RETURN ABSURDITY STATUS
        // "Normal" if absurdityFactor < 3.14, "Absurd" otherwise
    }
    
    public boolean canTimeTravel() {
        // TODO: RETURN TRUE IF TIME DILATION IS POWER OF 2 AND REALITY IS STABLE
    }
    
    public boolean isQuantumStable() {
        // TODO: RETURN TRUE IF QUANTUM VALUE IS POSITIVE
    }
    
    public int getChaosLevel() {
        // TODO: RETURN CHAOS LEVEL
        // Return number of chaos data entries
    }
    
    @Override
    public boolean equals(Object obj) {
        // TODO: IMPLEMENT EQUALS METHOD
    }
    
    @Override
    public int hashCode() {
        // TODO: IMPLEMENT HASHCODE METHOD
    }
    
    @Override
    public String toString() {
        // TODO: IMPLEMENT TOSTRING METHOD
    }
}

// ===== MAIN METHOD FOR TESTING =====
public class ImmutabilityDemo {
    public static void main(String[] args) {
        System.out.println("=== Immutability Demo Challenge ===");
        
        // TODO: UNCOMMENT AND TEST EACH SECTION AS YOU COMPLETE THE EXERCISES
        
        // Test Exercise 1: ImmutablePerson
        /*
        System.out.println("\n--- Testing ImmutablePerson ---");
        List<String> hobbies = Arrays.asList("Reading", "Swimming", "Coding");
        ImmutablePerson person = new ImmutablePerson("John", "Doe", 1234567890L, 
                                                   "john@email.com", "123-456-7890", 
                                                   "123 Main St", hobbies);
        
        System.out.println("Full name: " + person.getFullName());
        System.out.println("Age: " + person.getAge());
        System.out.println("Hobbies: " + person.getHobbies());
        System.out.println("Is adult: " + person.isAdult());
        
        // Try to modify hobbies (should not affect original)
        List<String> personHobbies = person.getHobbies();
        personHobbies.add("Gaming"); // This should not affect the original
        System.out.println("Original hobbies unchanged: " + person.getHobbies());
        */
        
        // Test Exercise 2: ImmutableBankAccount
        /*
        System.out.println("\n--- Testing ImmutableBankAccount ---");
        List<String> initialHistory = Arrays.asList("Account created");
        ImmutableBankAccount account = new ImmutableBankAccount("ACC123", 1000.0, 
                                                               "Alice", "Savings", 
                                                               1234567890L, initialHistory, true);
        
        System.out.println("Initial balance: " + account.getBalance());
        
        ImmutableBankAccount afterDeposit = account.deposit(500.0);
        System.out.println("After deposit: " + afterDeposit.getBalance());
        System.out.println("Original unchanged: " + account.getBalance());
        
        ImmutableBankAccount afterWithdrawal = afterDeposit.withdraw(200.0);
        System.out.println("After withdrawal: " + afterWithdrawal.getBalance());
        System.out.println("Transaction count: " + afterWithdrawal.getTransactionCount());
        */
        
        // Test Exercise 3: ImmutableConfiguration
        /*
        System.out.println("\n--- Testing ImmutableConfiguration ---");
        ImmutableConfiguration config = ImmutableConfiguration.builder()
            .databaseUrl("jdbc:mysql://localhost:3306/mydb")
            .port(3306)
            .timeout(30)
            .maxConnections(100)
            .debug(true)
            .allowedUser("admin")
            .allowedUser("user1")
            .setting("cache.enabled", true)
            .setting("log.level", "INFO")
            .build();
        
        System.out.println("Database URL: " + config.getDatabaseUrl());
        System.out.println("Allowed users: " + config.getAllowedUsers());
        System.out.println("Settings: " + config.getSettings());
        System.out.println("Is user allowed: " + config.isUserAllowed("admin"));
        */
        
        // Test Exercise 4: ImmutableTimeMachine
        /*
        System.out.println("\n--- Testing ImmutableTimeMachine ---");
        List<String> initialStream = Arrays.asList("Time machine created");
        Map<String, Object> initialAnomalies = new HashMap<>();
        ImmutableTimeMachine timeMachine = new ImmutableTimeMachine(2023, 1969, 
                                                                   "stable", 0, 
                                                                   initialStream, false, 
                                                                   initialAnomalies);
        
        System.out.println("Current year: " + timeMachine.getCurrentYear());
        System.out.println("Can time travel: " + timeMachine.canTimeTravel());
        
        ImmutableTimeMachine traveled = timeMachine.travelTo(1969);
        System.out.println("After travel: " + traveled.getCurrentYear());
        System.out.println("Paradox count: " + traveled.getParadoxCount());
        System.out.println("Time stream: " + traveled.getTimeStream());
        */
        
        // Test Exercise 5: AbsurdImmutable
        /*
        System.out.println("\n--- Testing AbsurdImmutable ---");
        Map<String, Object> initialChaos = new HashMap<>();
        AbsurdImmutable absurd = new AbsurdImmutable(42, "visible", 3.14, null, 
                                                    8L, 13, Math.PI, initialChaos);
        
        System.out.println("Reality level: " + absurd.getRealityLevel());
        System.out.println("Reality stable: " + absurd.isRealityStable());
        
        AbsurdImmutable withChaos = absurd.addChaosData("chaos_key", "chaos_value");
        System.out.println("Chaos level: " + withChaos.getChaosLevel());
        System.out.println("Absurdity status: " + withChaos.getAbsurdityStatus());
        System.out.println("Can time travel: " + withChaos.canTimeTravel());
        */
        
        System.out.println("\n=== All immutability exercises completed! ===");
    }
}

// ===== IMPLEMENTATION HINTS =====

/*
 * HINT 1: Immutability Principles
 * - Make class final to prevent inheritance
 * - Make all fields final
 * - Don't provide setter methods
 * - Make defensive copies of collections
 * - Return defensive copies from getters
 */

/*
 * HINT 2: Defensive Copying
 * - Create new collections in constructor
 * - Return new collections from getters
 * - Use Collections.unmodifiableList/Set/Map for extra safety
 * - Never return direct references to internal collections
 */

/*
 * HINT 3: Builder Pattern
 * - Create static inner Builder class
 * - Use method chaining for fluent API
 * - Validate parameters in builder methods
 * - Create immutable object in build() method
 */

/*
 * HINT 4: Integration with Previous Concepts
 * - Use interfaces to define contracts
 * - Implement proper equals/hashCode/toString
 * - Use encapsulation with private constructors
 * - Combine with access modifiers for security
 */

/*
 * HINT 5: Absurd Immutability
 * - Think outside the box for absurd scenarios
 * - Use "impossible" validations
 * - Create methods that behave unpredictably
 * - Implement "quantum" behavior with random numbers
 */

// ===== ADVANCED CHALLENGES =====

/*
 * ADVANCED CHALLENGE 1: Quantum Immutability
 * 
 * Create immutable objects that behave differently based on
 * "quantum" events (random numbers, time, etc.).
 */

/*
 * ADVANCED CHALLENGE 2: Time-Traveling Immutability
 * 
 * Implement immutable objects that can "travel back in time"
 * by maintaining a history of all changes and allowing rollback.
 */

/*
 * ADVANCED CHALLENGE 3: Parallel Universe Immutability
 * 
 * Create immutable objects that can exist in multiple "parallel universes"
 * with different states simultaneously.
 */
