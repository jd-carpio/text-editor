package edu.grinnell.csc207.inheritance;

public abstract class AbstractEmployee implements Employee{
    protected String name;
    protected String id;

    public AbstractEmployee (String name, String id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public abstract int getSalary();

    public String makeWorkNoise() {
        return "I am an employee";
    }    
}
