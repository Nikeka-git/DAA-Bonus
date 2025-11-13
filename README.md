# Edge Removal from a Minimum Spanning Tree (MST)

## Description
This program builds a Minimum Spanning Tree (MST) from a given undirected weighted graph, then demonstrates:
1. Displaying the MST edges.
2. Removing one edge from the MST.
3. Showing the resulting disconnected components.
4. Finding an efficient replacement edge that reconnects the components.
5. Displaying the new MST after reconnection.

The goal is to show both MST construction and efficient edge replacement handling.

---

## How to Run

### Steps:
1. Open the project in your IDE (e.g., IntelliJ IDEA).
2. Open the `Main.java` file.
3. Run the `Main` class directly from the IDE (green “Run” button).
4. (Optional) If the program expects a file input (e.g., `graph.txt`), specify the file path in the IDE’s run configuration as a program argument.

---

## Input Format
The input graph should be provided as a text file (e.g., `graph.txt`) with the following format:

n m
u1 v1 w1
u2 v2 w2
...
um vm wm

markdown
Копировать код

Where:
- `n` — number of vertices
- `m` — number of edges
- `ui`, `vi` — vertices of the i-th edge
- `wi` — weight of the i-th edge

Example:  
6 9  
1 2 3  
1 3 1  
2 3 7  
2 4 5   
3 4 4  
3 5 2  
4 5 6  
4 6 8  
5 6 9  

---

## Expected Output
The program will:
1. Display the edges included in the MST.
2. Remove one selected edge.
3. Show the components formed after removal.
4. Find and display the replacement edge (if it exists).
5. Show the updated MST after reconnection.

Example (console output):
MST before removal:
1 - 3 (1)
3 - 5 (2)
1 - 2 (3)
3 - 4 (4)
4 - 6 (8)

Removing edge: 4 - 6 (8)
Components after removal: [1,2,3,4,5] and [6]
Replacement edge found: 2 - 6 (7)

New MST:
1 - 3 (1)
3 - 5 (2)
1 - 2 (3)
3 - 4 (4)
2 - 6 (7)
