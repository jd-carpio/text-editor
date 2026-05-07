package edu.grinnell.csc207.texteditor;

/**
 * A gap buffer-based implementation of a text buffer.
 */
public class GapBuffer implements Buffer {
    private char[] buffer;

    private int bufSize;

    private int strSize = 0;

    private int cursorIndex;

    private int afterIndex;

    /**
     * Constructor that creates the gap buffer with a default size of 10.
     */
    public GapBuffer() {
        bufSize = 10;
        cursorIndex = 0;
        afterIndex = bufSize;

        buffer = new char[bufSize];
    }

    /**
     * Doubles the size of the buffer when the gap runs out of space.
     */
    public void expandBuffer() {

        char[] temp = new char[bufSize * 2];

        for (int i = 0; i < cursorIndex; i++) {
            temp[i] = buffer[i];
        }

        int newAfterIndex = (bufSize * 2) - (bufSize - afterIndex);

        for (int i = afterIndex; i < bufSize; i++) {
            temp[newAfterIndex + (i - afterIndex)] = buffer[i];
        }

        afterIndex = newAfterIndex;
        buffer = temp;
        bufSize *= 2;
    }

    /**
     * Inserts a character at the current cursor position.
     *
     * @param ch the character to insert
     */
    public void insert(char ch) {
        if (cursorIndex == afterIndex) {
            expandBuffer();
        }
        buffer[cursorIndex] = ch;
        cursorIndex++;
        strSize++;
    }

    /**
     * Deletes the character immediately before the cursor.
     */
    public void delete() {
        cursorIndex = Math.max(0, cursorIndex - 1);
        strSize = Math.max(0, strSize - 1);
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
        if (cursorIndex > 0) {
            cursorIndex--;
            afterIndex--;
            buffer[afterIndex] = buffer[cursorIndex];
        }

    }

    /**
     * Moves the cursor one position to the right.
     */
    public void moveRight() {
        if (afterIndex < bufSize) {
            buffer[cursorIndex] = buffer[afterIndex];
            cursorIndex++;
            afterIndex++;
        }
    }

    /**
     * Returns the number of characters currently in the buffer.
     *
     * @return the size of the text
     */
    public int getSize() {
        return strSize;
    }

    /**
     * Returns the character at a given index in the text.
     *
     * @param i the index of the character to retrieve
     * @return the character at that index
     */
    public char getChar(int i) {
        if (i < cursorIndex) {
            return buffer[i];
        } else {
            return buffer[afterIndex + (i - cursorIndex)];
        }
    }

    /**
     * Builds and returns the full text currently stored in the buffer.
     *
     * @return the text as a string
     */
    public String toString() {
        char[] str = new char[strSize];
        for (int i = 0; i < strSize; i++) {
            str[i] = getChar(i);
        }

        String ret = new String(str);

        return ret;
    }
}
