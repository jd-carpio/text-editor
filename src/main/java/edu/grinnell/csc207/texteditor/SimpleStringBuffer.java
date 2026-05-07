package edu.grinnell.csc207.texteditor;

/**
 * A naive implementation of a text buffer using a <code>String</code>.
 */
public class SimpleStringBuffer implements Buffer {

    private String buffer;

    private int cursorIndex;

    /**
     * Constructor that creates an empty buffer with the cursor at position 0.
     */
    public SimpleStringBuffer() {
        this.buffer = "";
        this.cursorIndex = 0;
    }

    /**
     * Inserts a character at the current cursor position.
     *
     * @param ch the character to insert
     */
    public void insert(char ch) {
        int end = buffer.length();
        buffer = buffer.substring(0, cursorIndex) + ch + buffer.substring(cursorIndex, end);
        cursorIndex++;
    }

    /**
     * Deletes the character immediately before the cursor.
     */
    public void delete() {
        int end = buffer.length();
        if (cursorIndex > 0) {
            buffer = buffer.substring(0, cursorIndex - 1) + buffer.substring(cursorIndex, end);
            cursorIndex--;
        }
    }

    /**
     * Returns the current cursor position in the text.
     *
     * @return the cursor index
     */
    public int getCursorPosition() {
        return cursorIndex;
    }

    /**
     * Moves the cursor one position to the left.
     */
    public void moveLeft() {
        cursorIndex = Math.max(0, cursorIndex - 1);
    }

    /**
     * Moves the cursor one position to the right.
     */
    public void moveRight() {
        cursorIndex = Math.min(buffer.length(), cursorIndex + 1);
    }

    /**
     * Returns the number of characters currently in the buffer.
     *
     * @return the size of the text
     */
    public int getSize() {
        return buffer.length();
    }

    /**
     * Returns the character at a given index in the text.
     *
     * @param i the index of the character to retrieve
     * @return the character at that index
     */
    public char getChar(int i) {
        if (i >= buffer.length() || i < 0) {
            throw new IndexOutOfBoundsException(i);
        } else {
            return buffer.charAt(i);
        }
    }

    /**
     * Builds and returns the full text currently stored in the buffer.
     *
     * @return the text as a string
     */
    @Override
    public String toString() {
        return buffer;
    }
}
