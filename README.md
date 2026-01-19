## Deadlock Hotel System

Java multithreading project demonstrating deadlock using synchronized blocks.

### About Project
This project simulates a hotel where two guests try to book two rooms.
- Guest-1 books Room A first, then Room B.
- Guest-2 books Room B first, then Room A.
This can cause a **deadlock**, where each guest is waiting for the other to release a room.

### Concepts Used
- Thread
- synchronized blocks
- Deadlock in multithreading

### How It Works
- Two guest threads are created
- Each tries to book two rooms in opposite order
- If timing matches, both threads wait forever (deadlock)
- Demonstrates hold-and-wait condition

### How to Run
javac HotelDeadlockSystem.java
java HotelDeadlockSystem

### Sample Output
Guest-1 booked Room A
Guest-2 booked Room B
(Deadlock occurs, program waits indefinitely)

### Author
Sakshi
