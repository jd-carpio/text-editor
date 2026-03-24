# CSC 207: Text Editor

**Authors**: Juan Diego Carpio, Eva Kapoor

## Resources Used

+ https://osera.cs.grinnell.edu/ttap/data-structures-labs/text-editor.html
+ ...
+ ...

## Changelog

_(TODO: fill me in with a log of your committed changes)_

## Part 2

Input(s): A character ch, the length of the string
Critical operation: generation of new string
T(n) = 4
T(n) in O(1)

Since 4 new strings are being generated for each call to insert(), the number of strings generated builds up rapidly. For instance, after 10 calls to insert(), 40 new strings have been generated. This is highly inefficient.


