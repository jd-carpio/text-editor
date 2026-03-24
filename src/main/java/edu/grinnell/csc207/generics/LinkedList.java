package edu.grinnell.csc207.generics;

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

    public LinkedList() {
    this.first = null;
    }

    /**
     * Adds <code>value</code> to the end of the list
     * 
     * @param value the value to add to the end of the list
     */
    public void add(T value) {
        if(first == null) {
            first = new Node(value, null);
        } else {
            Node current = this.first;
            while(current.next != null) {
                current = current.next;
            }
            current.next =  new Node(value, null);
        }
    }

    public int size() {
        int count = 0;
        Node current = this.first;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }
    
    public T get(int index) {
        if(index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException(index);
        }

        if(index == 0) {
            return first.value;
        }

        else {
            Node current = this.first;
            for(int i = 0; i < index; i++) {
                current = current.next;
            }

            return current.value;
        }
    }

    public T remove(int index) {
    if (index < 0 || (index == 0 && first == null) || index >= size()) {
        throw new IndexOutOfBoundsException(index);
    }
    if(index == 0) {
        T val = first.value;
        first = first.next;
        return val;
    } 
    else {

    Node current = this.first;
    for(int i = 0; i < index - 1; i++) {
        current = current.next;
    }

    T val = current.next.value;
    current.next = current.next.next;
    return val;
    }
}
}
    