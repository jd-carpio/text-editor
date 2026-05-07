package edu.grinnell.csc207.inheritance;

/** An accountant. */
public class Accountant extends AbstractEmployee {

    /**
     * Constructs a new accountant
     * 
     * @param name the accountant's name
     * @param id   the accountant's ID
     */
    public Accountant(String name, String id) {
        super(name, id);
    }

    /** 
     * The salary of the accountant
     * @return the account's salary 
     * */
    @Override
    public int getSalary() {
        return 80000;
    }

    /** 
     * The noise of the accountant
     * @return the account's noise 
     * */
    @Override
    public String makeWorkNoise() {
        return "$$$";
    }
}