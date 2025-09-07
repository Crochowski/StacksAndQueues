# Stack, Queue, and List Implementations

A Java implementation of the following ADTs :
- Stack
- Queue

Static (array-based) and dynamic (doubly linked list-based)
implementations are provided for each ADT.
## Project Structure

### Interfaces
(All interfaces provided by University Lecturer)
- `Stack.java` – Interface for a stack (`push`, `pop`, `peek`, `empty`)
- `Queue.java` – Interface for a queue (`enqueue`, `dequeue`, `next`, `empty`)
- `List.java` – Interface for a doubly linked list (prepend, append, get/delete first/last, empty)

### Implementations
(All implementations done by myself)
- `ArrayStack.java` – Array-based stack implementation
- `DynamicStack.java` – Stack implemented using a doubly linked list
- `ArrayQueue.java` – Array-based queue implementation (circular array)
- `DynamicQueue.java` – Queue implemented using a doubly linked list
- `DoubleLinkedList.java` – Implementation of the `List` interface using a doubly linked list

## Features

### Stack
- Push elements onto the stack
- Pop elements from the stack
- Peek at the top element without removal
- Check if the stack is empty
- Implemented with both:
    - Fixed-size array (`ArrayStack`)
    - Dynamic doubly linked list (`DynamicStack`)

### Queue
- Enqueue elements at the tail
- Dequeue elements from the head
- Peek at the next element without removal
- Check if the queue is empty
- Implemented with both:
    - Circular array (`ArrayQueue`)
    - Dynamic doubly linked list (`DynamicQueue`)

### Doubly Linked List
- Prepend and append elements
- Retrieve and delete first/last elements
- Check if the list is empty
- Utilised by the dynamic implementations of the stack and queue

## How to Run

### Prerequisites
- Java 17 or later
- An IDE such as IntelliJ IDEA or Eclipse

### Running
1. Clone the repository:
   ```bash
   git clone https://github.com/Crochowski/StacksAndQueues.git
   cd StacksAndQueues
   ```
2. Open the project in your IDE.
3. Run from any of the non-interface Java classes.