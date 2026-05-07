package edu.grinnell.csc207.texteditor;

import com.googlecode.lanterna.terminal.DefaultTerminalFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TextCharacter;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;

/**
 * The driver for the TextEditor Application.
 */
public class TextEditor {

    /**
     * Draws the current buffer to the screen
     * @param buf the gap buffer that we will use to draw
     * @param screen the screen to draw the text into
     * @throws IOException if we fail to get the screen
     */
    public static void drawBuffer(GapBuffer buf, Screen screen) throws IOException {
        screen.clear();
        for (int i = 0; i < buf.getSize(); i++) {
            char c = buf.getChar(i);
            TextCharacter ch = TextCharacter.fromCharacter(c)[0];
            screen.setCharacter(i, 0, ch);
        }
        screen.setCursorPosition(new TerminalPosition(buf.getCursorPosition(), 0));
        screen.refresh();
    }

    /**
     * The main entry point for the TextEditor application.
     * 
     * @param args command-line arguments.
     * @throws IOException if the screen or file operations fail
     */
    public static void main(String[] args) throws IOException {
        if (args.length != 1) {
            System.err.println("Usage: java TextEditor <filename>");
            System.exit(1);
        }

        GapBuffer buf = new GapBuffer();

        Path path = Paths.get(args[0]);
        if (Files.exists(path) && Files.isRegularFile(path)) {
            String contents = Files.readString(path);
            for (int i = 0; i < contents.length(); i++) {
                buf.insert(contents.charAt(i));
            }
        }
        
        Screen screen = new DefaultTerminalFactory().createScreen();
        screen.startScreen();


        boolean isRunning = true;
        while (isRunning) {
            drawBuffer(buf, screen);
            KeyStroke stroke = screen.readInput();
            if (stroke.getKeyType() == KeyType.Character) {
                buf.insert(stroke.getCharacter());
            } else if (stroke.getKeyType() == KeyType.ArrowLeft) {
                buf.moveLeft();
            } else if (stroke.getKeyType() == KeyType.ArrowRight) {
                buf.moveRight();
            } else if (stroke.getKeyType() == KeyType.Backspace) {
                buf.delete();
            } else if (stroke.getKeyType() == KeyType.Escape) {
                isRunning = false;
            }
        }

        screen.stopScreen();

        Files.writeString(path, buf.toString());
    }
}
