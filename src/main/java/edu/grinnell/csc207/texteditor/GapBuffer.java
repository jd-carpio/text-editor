package edu.grinnell.csc207.texteditor;

/**
 * A gap buffer-based implementation of a text buffer.
 */
public class GapBuffer implements Buffer {
    private char[] buffer;
    
    private int bufSize;
    private int strSize;
    private int cursorIndex;
    private int afterIndex;

    public GapBuffer() {
        bufSize = 10;
        cursorIndex = 0;
        afterIndex = 7;
        
        buffer = new char[bufSize];
    }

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

    public void insert(char ch) {
        if (cursorIndex == afterIndex) {
            expandBuffer();
        }
        buffer[cursorIndex] = ch;
        cursorIndex = Math.min(bufSize, cursorIndex + 1);
        strSize++;
    }

    public void delete() {
       cursorIndex = Math.max(0, cursorIndex - 1);
       strSize = Math.max(0, strSize - 1);
    }

    public int getCursorPosition() {
        return cursorIndex;
    }

    public void moveLeft() {
        if (cursorIndex > 0) {
            cursorIndex--;
            afterIndex--;
            buffer[afterIndex] = buffer[cursorIndex];
        }
        
    }

    public void moveRight() {
        if (afterIndex < bufSize) {
        buffer[cursorIndex] = buffer[afterIndex];
        cursorIndex++;
        afterIndex++;
        }
    }

    public int getSize() {
        return strSize;
    }

    public char getChar(int i) {
        if (i < cursorIndex) {
            return buffer[i];
        } else {
            return buffer[afterIndex + (i - cursorIndex)];
        }
    }

    public String toString() {
        char[] str = new char[strSize];
        for (int i = 0; i < strSize; i++) {
            str[i] = getChar(i);
        }

        String ret = new String(str);
        
        return ret;
    }
}
