# 🧩 A\* Pathfinding & Maze Generation Visualizer

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Algorithms](https://img.shields.io/badge/Algorithms-A_Star_&_DFS-000000?style=for-the-badge)
![Zero Dependencies](https://img.shields.io/badge/Zero_Dependencies-4CAF50?style=for-the-badge)

A fully custom-built visualization tool in Java that generates a perfect, solvable maze using **Recursive Backtracking (DFS)** and then solves it in real-time using the **A\* (A-Star) Pathfinding Algorithm**. Built from scratch with zero external libraries.

## 🚀 The Simulation in Action

_(Insert your GIF here! Show the AI solving the maze)_

## 🧠 Core Algorithms Implemented

### 1. The World Builder: Recursive Backtracking (DFS)

Before the AI can navigate, it needs a world. The maze is generated instantly in the background using a Depth-First Search algorithm:

- Uses a `Stack` to manage state and backtrack when hitting dead ends.
- Carves paths by removing walls between adjacent grid cells.
- Guarantees a perfect maze (every cell is reachable, no closed loops).

### 2. The Solver: A\* (A-Star) Pathfinding

Once the maze is built, the A\* algorithm is unleashed to find the absolute shortest path from the top-left to the bottom-right corner.

- **$G$-Cost:** Distance from the starting node.
- **$H$-Cost (Heuristic):** Estimated Euclidean distance to the target.
- **$F$-Cost:** The sum of $G$ and $H$. The algorithm always evaluates the node with the lowest $F$-Cost first.
- **Visuals:** \* 🟩 **Green (Open Set):** Nodes currently being evaluated.
  - 🟥 **Red (Closed Set):** Dead ends and already evaluated nodes.
  - 🟦 **Blue (Path):** The current optimal path traced back to the start.

## ⚙️ Architecture (OOP)

- **`Cell.java`**: The fundamental building block. Holds wall states, visited flags, and A\* math variables (g, h, f).
- **`Grid.java`**: Manages the 2D array matrix and runs the DFS maze generation logic.
- **`AStar.java`**: The AI brain. Manages the Open/Closed sets and calculates heuristics.
- **`Main.java`**: The UI and Game Loop engine using Java Swing/AWT.

## 💻 How to Run Locally

1. Clone the repository:
   ```bash
   git clone [https://github.com/0zan0cak/AStar-Maze-Solver.git](https://github.com/0zan0cak/AStar-Maze-Solver.git)
   ```
