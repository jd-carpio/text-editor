package edu.grinnell.csc207.texteditor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import net.jqwik.api.*;
import net.jqwik.api.constraints.*;

public class SimpleStringBufferTests {
    
    @Test
    public void insertDelete() {
        SimpleStringBuffer s = new SimpleStringBuffer();
        s.insert('c');
        s.insert('s');
        s.insert('c');
        s.insert('2');
        s.insert('0');
        s.insert('7');
        assertEquals("csc207", s.toString());
        s.delete();
        s.delete();
        s.delete();
        assertEquals("csc", s.toString());
    }

    @Test
    public void movingCursor() {
        SimpleStringBuffer s = new SimpleStringBuffer();
        s.insert('c');
        s.insert('s');
        s.insert('&');
        s.insert('g');
        s.insert('c');
        assertEquals(5, s.getSize());
        assertEquals(5, s.getCursorPosition());
        s.moveLeft();
        s.moveLeft();
        s.moveRight();
        assertEquals(4, s.getCursorPosition());
        assertEquals('&', s.getChar(2));
    }

   @Test
    public void edgeCaseCursor() {
        SimpleStringBuffer s = new SimpleStringBuffer();
        s.insert('c');
        s.insert('s');
        assertEquals(2, s.getSize());
        assertEquals(2, s.getCursorPosition());
        s.moveLeft();
        s.moveLeft();
        s.moveLeft();
        s.moveLeft();
        assertEquals(0, s.getCursorPosition());    
        s.moveRight();
        s.moveRight();
        s.moveRight();
        s.moveRight();
        assertEquals(2, s.getCursorPosition());       
    }

    @Test
    public void edgeDelete() {
        SimpleStringBuffer s = new SimpleStringBuffer();
        s.insert('c');
        s.insert('s');
        s.delete();
        s.delete();
        s.delete();
        s.delete();
        assertEquals(0, s.getCursorPosition());    
        assertEquals(0, s.getSize());       
    }

    @Property
    public boolean bufferSize (@ForAll @IntRange(min = 0, max = 1000) int sz) {
        SimpleStringBuffer s = new SimpleStringBuffer();
        for (int i = 0; i < sz; i++) {
            s.insert('a');
        }
        return s.getSize() == sz;
    }
}
