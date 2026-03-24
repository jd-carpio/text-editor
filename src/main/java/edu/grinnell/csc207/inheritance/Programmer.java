package edu.grinnell.csc207.inheritance;

/** A programmer. */
public class Programmer extends AbstractEmployee {

    /**
     * Constructs a new programmer.
     *
     * @param name the programmer's name.
     * @param id the programmer's ID.
     */
    public Programmer(String name, String id) {
        super(name, id);
    }
    
    @Override
    /** @return the programmer's salary. */
    public int getSalary() {
        return 80000 * 2;
    }

    @Override
    /** @return the programmer's work noise. */
    public String makeWorkNoise() {
        return "Clack clack clack";
    }

}
