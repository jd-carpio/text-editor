package edu.grinnell.csc207.generics;

/**
 * Linked list implementation for ADT
*/
public class LinkedList<T> {
    private class Node {
        public T value;

        public Node next;

        public Node(T value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node first;

    /**
     * Constructor that creates the linked list with no elements inside
    */
    public LinkedList() {
        this.first = null;
    }

    /**
     * Adds <code>value</code> to the end of the list
     * 
     * @param value the value to add to the end of the list
     */
    public void add(T value) {
        if (first == null) {
            first = new Node(value, null);
        } else {
            Node current = this.first;
            while (current.next != null) {
                current = current.next;
            }
            current.next = new Node(value, null);
        }
    }

    /**
     * Counts the size of the linked list
     * @return the size of the list
    */
    public int size() {
        int count = 0;
        Node current = this.first;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    /**
     * Returns the specific value of certain index
     * @param index takes an int index that needs to be within the range of the size of the list
     * @return the value in the linked list at index 
     */
    public T get(int index) {
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException(index);
        }

        if (index == 0) {
            return first.value;
        } else {
            Node current = this.first;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }

            return current.value;
        }
    }

    /**
     * Removes the element of the list and returns it
     * @param index the index of the list (needs to be in the bounds or throws exception error)
     * @return the element of the list in the certain index
     */
    public T remove(int index) {
        if (index < 0 || (index == 0 && first == null) || index >= size()) {
            throw new IndexOutOfBoundsException(index);
        }
        if (index == 0) {
            T val = first.value;
            first = first.next;
            return val;
        } else {

            Node current = this.first;
            for (int i = 0; i < index - 1; i++) {
                current = current.next;
            }

            T val = current.next.value;
            current.next = current.next.next;
            return val;
        }
    }
}
