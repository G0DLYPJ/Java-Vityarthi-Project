package edu.ccrm.domain;

/**
 * An abstract base class for Student and Instructor.
 * It demonstrates abstraction by defining a common structure and
 * an abstract method that subclasses must implement.
 */
public abstract class Person {
    private int id;
    private Name name;

    public Person(int id, Name name) {
        this.id = id;
        this.name = name;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Name getName() {
        return name;
    }

    public void setName(Name name) {
        this.name = name;
    }
    
    /**
     * An abstract method to be implemented by subclasses to provide their specific details.
     * This is an example of abstraction.
     * @return A string containing the details of the person.
     */
    public abstract String getDetails();
}
