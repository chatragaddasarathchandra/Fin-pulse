# FinPulse: Intelligent Financial Fraud Detection & Banking Analytics System

FinPulse is a Java-based digital banking and financial analytics platform. It implements advanced Data Structures and Algorithms (DSA) to manage accounts, detect fraudulent activities, optimize investment allocations, sort large transaction IDs, and schedule settlements.

## Key Features & DSA Implementations

1. **Trees & Balanced Search Structures (M1)**:
   - Binary Search Tree (BST) for account retrieval by account number.
   - AVL Tree for balancing transactions by value/time.
   - In-order tree traversals to generate sorted reports.
2. **Multiway Trees & Range Query Structures (M2)**:
   - B-Tree for indexing large scale transactions.
   - Segment Tree for range sum queries (total transactions in a range).
   - Fenwick Tree for running cumulative prefix computations.
3. **Graph Algorithms for Financial Networks (M3)**:
   - Directed transaction network graph between accounts.
   - Breadth-First Search (BFS) to inspect transaction path connectivity.
   - Depth-First Search (DFS) for transaction loop (cycle) detection.
   - Kruskal's Minimum Spanning Tree (MST) for layout/cost optimization.
4. **Shortest Path Optimization (M4)**:
   - Dijkstra's Algorithm for minimum transaction fee/cost path between accounts.
   - Bellman-Ford Algorithm for detecting negative weight loops (arbitrage loops).
   - Floyd-Warshall Algorithm for all-pairs transaction paths.
   - Topological Sort for scheduling financial settlement dependencies.
5. **Advanced Sorting & Data Ranking (M5)**:
   - Merge Sort for stable sorting of transaction history by timestamp.
   - Quick Sort to rank accounts by credit score.
   - Heap Sort to rank financial fraud alerts by risk score.
   - Radix Sort for sorting numeric transaction IDs.
6. **Greedy & Dynamic Programming (M6)**:
   - Activity Selection to schedule non-overlapping audit operations.
   - Fractional Knapsack to maximize returns on fractional asset purchases.
   - 0/1 Knapsack to select discrete asset portfolios.
   - Edit Distance & Longest Common Subsequence (LCS) to verify transaction descriptions and document text similarity.

---

## How to Import in Eclipse

1. Open Eclipse IDE.
2. Select **File -> Import...** from the top menu.
3. Choose **General -> Existing Projects into Workspace** and click **Next**.
4. Choose **Select root directory** and browse to the extracted `finpulse` folder.
5. Check the `finpulse` project in the list and click **Finish**.
6. The project will load automatically using the configured `.project` and `.classpath`.

## How to Run (Command Line)

To compile:
```bash
javac -d bin src/com/finpulse/model/*.java src/com/finpulse/trees/*.java src/com/finpulse/multiway/*.java src/com/finpulse/graph/*.java src/com/finpulse/shortestpath/*.java src/com/finpulse/sorting/*.java src/com/finpulse/greedy_dp/*.java src/com/finpulse/Main.java
```

To run:
```bash
java -cp bin com.finpulse.Main
```
Use the `--auto-run` flag to bypass the interactive menu and run the full automated diagnostics suite immediately:
```bash
java -cp bin com.finpulse.Main --auto-run
```
