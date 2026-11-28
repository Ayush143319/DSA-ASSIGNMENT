# Stack Using Singly Linked List (Java)

Data Structures and Algorithms assignment: a LIFO Stack built on a hand-made singly linked list
(no `java.util.Stack`, no `ArrayList`/`LinkedList`/collections).

## Files
| File | Purpose |
|------|---------|
| `Node.java` | Node with `data` and `next` |
| `Stack.java` | `push`, `pop`, `peek`, `isEmpty`, `size`, `display`, `findMiddle` |
| `Challenges.java` | Reverse string, palindrome, reverse a stack, middle element |
| `Main.java` | Sample test case, edge cases and challenge demos |

## Run
```
javac *.java
java Main
```

## Design notes
- The head of the list is the top of the stack, so `push` and `pop` are O(1).
- `size` is tracked in a counter, so `size()` is O(1).
- On an empty stack `pop()` prints `Stack Underflow` and returns `Integer.MIN_VALUE` as a sentinel.
- Middle element uses slow/fast pointers (one pass). For even sizes it returns the second middle from the top.
