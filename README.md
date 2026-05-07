# CSC 207: Text Editor

**Authors**: Juan Diego Carpio, Eva Kapoor

## Resources Used

+ https://osera.cs.grinnell.edu/ttap/data-structures-labs/text-editor.html
+ https://docs.oracle.com/javase/8/docs/api/java/lang/Math.html - Used documentation for Math.max

## Changelog

+ final corrections by jd-carpio
    Worked in the final corrections. Debugged implementation of Buffer.java function. Corrected style errors. Added comments as documentation for all methods in multiple java files. Corrected part 2 of README file.
+ update by jd-carpio
    Updated and debuged some implementations in GapBuffer and TextEditor
+ Co-authored-by: ek2902, 15 files changed.
    Developed some functions in the the LinkedList.java, used abstraction to update AbstractEmployee.java along with modifications to Accountant, CEO, Manager, Programmer, etc. Developed some implementations of SimpleStringBuffer and GapBuffer + some tests.
+ initial commit/propject files: Peter-Michael Osera

## Part 2

Input(s): A character ch, the length of the string
Critical operation: Addition of characters to the new string generated
Worst-case runtime: T(n) = 3n + 2
Best-case runtime: T(n) =  n + 2
 
T(n) in O(n)
 
The runtime complexity of the '+' concatenation operator is O(n), where n is the total length of both strings being concatenated (since it must create a new string and add all the characters from both strings into it). Here, we are using the concatenation operator twice on three strings with a total length of (n + 1), where n is the length of the buffer string.
 
In the best case, there are no characters before the cursor. Here, the time complexity is 0 + 1 + n +1 or (n + 2).
 
In the worst case, there are no characters after the cursor. Here, the time complexity is n + (n + 1) + (n + 1 + 0) or 3n + 2.
 
In all cases, the runtime complexity of insert() is linear, meaning that it scales with the length of the string. As such, due to the immutability of strings, insert() becomes grossly inefficient.


