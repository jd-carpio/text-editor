package edu.grinnell.csc207.inheritance;

import java.util.List;

/** A manager. */
public class Manager extends AbstractEmployee {

    private List<Employee> reportees;

    /**
     * Constructs a new manager.
     *
     * @param name      the manager's name.
     * @param id        the manager's ID.
     * @param reportees the manager's direct reports.
     */
    public Manager(String name, String id, List<Employee> reportees) {
        super(name, id);
        this.reportees = reportees;
    }

    /** 
     * Get the salary of the manager
     * @return the manager's salary. 
     * */
    @Override
    public int getSalary() {
        return 120000 * 3;
    }

    /** 
     * The noise of the manager
     * @return the manager's work noise. 
     * */
    @Override
    public String makeWorkNoise() {
        return "Do Work Do Work Do Work";
    }

}
