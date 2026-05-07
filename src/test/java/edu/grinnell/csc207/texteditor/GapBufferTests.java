package edu.grinnell.csc207.texteditor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import net.jqwik.api.*;
import net.jqwik.api.constraints.*;

public class GapBufferTests {
    @Test
    public void insertDelete() {
        GapBuffer s = new GapBuffer();
        s.insert('c');
        s.insert('s');
        s.insert('c');
        s.insert('2');
        s.insert('0');
        s.insert('8');
        s.insert('x');
        s.insert('d');
        s.insert('d');
        s.insert('d');
        s.insert('d');
        assertEquals(11, s.getSize());
        assertEquals("csc208xdddd", s.toString());
        s.delete();
        s.delete();
        s.delete();
        s.delete();
        s.delete();
        assertEquals("csc208", s.toString());
    }

    @Test
    public void expandWithAfterText() {
        GapBuffer s = new GapBuffer();
        s.insert('a');
        s.insert('b');
        s.insert('c');
        s.moveLeft();
        s.moveLeft();
        s.insert('x');
        s.insert('x');
        s.insert('x');
        s.insert('x');
        s.insert('x');
        s.insert('x');
        s.insert('x');
        s.insert('x');
        assertEquals("axxxxxxxxbc", s.toString());
    }

    @Test
    public void deleteEdge() {
        GapBuffer s = new GapBuffer();
        s.insert('c');
        s.insert('s');
        s.insert('c');
        s.delete();
        assertEquals("cs", s.toString());
        s.delete();
        s.delete();
        s.delete();
        s.delete();
        assertEquals(0, s.getSize());
        assertEquals("", s.toString());
    }

    @Test
    public void cursorEdge() {
        GapBuffer s = new GapBuffer();
        s.insert('c');
        s.insert('s');
        s.insert('c');
        s.moveLeft();
        s.moveLeft();
        assertEquals("csc", s.toString());

        s.moveLeft();
        s.moveLeft();
        s.moveLeft();
        s.moveLeft();
        s.insert('2');
        assertEquals("2csc", s.toString());
        s.delete();
        s.delete();
        s.delete();
        s.delete();
        assertEquals(0, s.getSize());
        assertEquals("", s.toString());
    }

     @Property
    public boolean bufferSize(@ForAll @IntRange(min = 0, max = 1000) int sz) {
        SimpleStringBuffer s = new SimpleStringBuffer();
        for (int i = 0; i < sz; i++) {
            s.insert('a');
        }
        return s.getSize() == sz;
    }
}
