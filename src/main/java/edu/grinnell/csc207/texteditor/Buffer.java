package edu.grinnell.csc207.texteditor;

/**
 * A buffer captures the backing data structure for our text editor.
 */
public interface Buffer {
    /**
     * Inserts a character at the current cursor position.
     * @param ch the character that we will insert
     */
    public void insert(char ch);

    /**
     * Deletes the character before the cursor.
     */
    public void delete();

    /**
     * Returns the current cursor position in the text.
     * @return the cursor index
     */
    public int getCursorPosition();

    /**
     * Moves the cursor to the left.
     */
    public void moveLeft();

    /**
     * Moves the cursor to the right.
     */
    public void moveRight();

    /**
     * Returns the number of characters in the buffer.
     * @return the size of the buffer
     */
    public int getSize();

    /**
     * Returns the character at a given index in the text.
     * @param i the index of the character
     * @return the character at that index
     */
    public char getChar(int i);

    /**
     * Builds and returns the full text currently stored in the buffer
     * @return the text as a string
     */
    public String toString();
}
