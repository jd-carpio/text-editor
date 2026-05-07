package edu.grinnell.csc207.inheritance;

/**
 * An abstract employee with a name and id that other employee types can extend.
 */
public abstract class AbstractEmployee implements Employee {
    protected String name;

    protected String id;

    /**
     * Constructor that creates an employee with a name and id.
     *
     * @param name the name of the employee
     * @param id the id of the employee
     */
    public AbstractEmployee(String name, String id) {
        this.name = name;
        this.id = id;
    }

    /**
     * Returns the name of the employee.
     *
     * @return the employee's name
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the id of the employee.
     *
     * @return the employee's id
     */
    public String getId() {
        return id;
    }


    /**
     * Returns the salary of the employee.
     *
     * @return the employee's salary
     */
    public abstract int getSalary();

    /**
     * Returns a noise that the employee makes while working.
     *
     * @return a string representing the work noise
     */
    public String makeWorkNoise() {
        return "I am an employee";
    }
}
