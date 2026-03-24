package edu.grinnell.csc207.texteditor;


/**
 * A naive implementation of a text buffer using a <code>String</code>.
 */
public class SimpleStringBuffer implements Buffer {

    private String buffer;
    private int cursorIndex;

    public SimpleStringBuffer() {
        this.buffer = "";
        this.cursorIndex = 0;
    }

    public void insert(char ch) {
        int end = buffer.length();
        buffer = buffer.substring(0, cursorIndex) + ch + buffer.substring(cursorIndex, end);
        cursorIndex++;
    }

    public void delete() {
        int end = buffer.length();
        if (cursorIndex > 0) {
            buffer = buffer.substring(0, cursorIndex - 1) + buffer.substring(cursorIndex, end);
            cursorIndex--;
        }
    }

    public int getCursorPosition() {
        return cursorIndex;
    }

    public void moveLeft() {
        cursorIndex = Math.max(0, cursorIndex - 1);
    }

    public void moveRight() {
        cursorIndex = Math.min(buffer.length(), cursorIndex + 1);
    }

    public int getSize() {
        return buffer.length();
    }

    public char getChar(int i) {
        if (i >= buffer.length() || i < 0) {
            throw new IndexOutOfBoundsException(i);
        } else {
            return buffer.charAt(i);
        }
    }

    @Override
    public String toString() {
        return buffer;
    }
}
