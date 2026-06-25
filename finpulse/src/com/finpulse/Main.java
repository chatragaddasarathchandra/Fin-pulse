package com.finpulse;

import com.finpulse.model.*;
import com.finpulse.trees.*;
import com.finpulse.multiway.*;
import com.finpulse.graph.*;
import com.finpulse.shortestpath.*;
import com.finpulse.sorting.*;
import com.finpulse.greedy_dp.*;

import java.util.*;

public class Main {
    private static BST accountBST = new BST();
    private static AVLTree transactionAVL = new AVLTree();
    private static BTree transactionBTree = new BTree(3); // Degree 3
    private static TransactionGraph txGraph = new TransactionGraph();

    // Data lists for sorting and optimization demos
    private static List<Account> accountList = new ArrayList<>();
    private static List<Transaction> transactionList = new ArrayList<>();
    private static List<Alert> alertList = new ArrayList<>();
    private static List<AuditOperation> auditList = new ArrayList<>();
    private static List<InvestmentAsset> investmentAssets = new ArrayList<>();
    private static List<PortfolioAsset> portfolioAssets = new ArrayList<>();
    private static List<SettlementTask> settlementTasks = new ArrayList<>();
    private static Map<String, List<String>> settlementDeps = new HashMap<>();

    public static void main(String[] args) {
        initializeSampleData();

        if (args.length > 0 && args[0].equals("--auto-run")) {
            runAutomatedDemo();
            return;
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n=======================================================");
            System.out.println("  FINPULSE: BANKING ANALYTICS & FRAUD DETECTION SYSTEM");
            System.out.println("=======================================================");
            System.out.println("1. Run Automated Full Diagnostics (M1 - M6 Demo)");
            System.out.println("2. Customer Accounts Manager (BST)");
            System.out.println("3. Transaction Database & Range Analytics (AVL, B-Tree, Segment, Fenwick)");
            System.out.println("4. Graph Networks & Fraud Alert Loops (BFS, DFS, MST)");
            System.out.println("5. Transfer Routing & Settlement Scheduler (Dijkstra, Bellman-Ford, Floyd, Topo)");
            System.out.println("6. Financial Records Sorting & Ranking (Merge, Quick, Heap, Radix)");
            System.out.println("7. Portfolio & Audit Optimization (Greedy, DP, LCS)");
            System.out.println("8. Exit");
            System.out.print("Choose an option (1-8): ");

            String choiceStr = scanner.nextLine();
            int choice = -1;
            try {
                choice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                // Keep it -1
            }

            switch (choice) {
                case 1:
                    runAutomatedDemo();
                    break;
                case 2:
                    manageAccounts(scanner);
                    break;
                case 3:
                    manageTransactions(scanner);
                    break;
                case 4:
                    manageGraph(scanner);
                    break;
                case 5:
                    manageRouting(scanner);
                    break;
                case 6:
                    manageSorting(scanner);
                    break;
                case 7:
                    manageOptimizations(scanner);
                    break;
                case 8:
                    System.out.println("Exiting FinPulse. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Please choose between 1 and 8.");
            }
        }
    }

    private static void initializeSampleData() {
        // Accounts
        Account a1 = new Account(1001, "Alice Smith", 50000.0, 780.0);
        Account a2 = new Account(1002, "Bob Jones", 15000.0, 620.0);
        Account a3 = new Account(1003, "Charlie Brown", 120000.0, 810.0);
        Account a4 = new Account(1004, "Diana Prince", 450.0, 520.0);
        Account a5 = new Account(1005, "Ethan Hunt", 3500.0, 710.0);

        accountBST.insert(a1);
        accountBST.insert(a2);
        accountBST.insert(a3);
        accountBST.insert(a4);
        accountBST.insert(a5);

        accountList.add(a1);
        accountList.add(a2);
        accountList.add(a3);
        accountList.add(a4);
        accountList.add(a5);

        // Transactions
        Transaction t1 = new Transaction(90001L, 1001, 1002, 1200.0, 10L, "Rent Payment");
        Transaction t2 = new Transaction(90002L, 1002, 1003, 3000.0, 12L, "Loan Repayment");
        Transaction t3 = new Transaction(90003L, 1003, 1001, 5000.0, 15L, "Consulting Fee");
        Transaction t4 = new Transaction(90004L, 1004, 1005, 150.0, 18L, "Groceries");
        Transaction t5 = new Transaction(90005L, 1005, 1004, 200.0, 20L, "Split Bill");
        // Arbitrage transaction loop with potential net negative weight (simulate rebate)
        Transaction t6 = new Transaction(90006L, 1001, 1003, -50.0, 22L, "Arbitrage Loop Step A");
        Transaction t7 = new Transaction(90007L, 1003, 1002, -60.0, 25L, "Arbitrage Loop Step B");
        Transaction t8 = new Transaction(90008L, 1002, 1001, 20.0, 28L, "Arbitrage Loop Step C");

        transactionAVL.insert(t1);
        transactionAVL.insert(t2);
        transactionAVL.insert(t3);
        transactionAVL.insert(t4);
        transactionAVL.insert(t5);
        transactionAVL.insert(t6);
        transactionAVL.insert(t7);
        transactionAVL.insert(t8);

        transactionBTree.insert(t1);
        transactionBTree.insert(t2);
        transactionBTree.insert(t3);
        transactionBTree.insert(t4);
        transactionBTree.insert(t5);

        transactionList.addAll(Arrays.asList(t1, t2, t3, t4, t5, t6, t7, t8));

        // Graph Build
        txGraph.addTransaction(1001, 1002, 1200.0);
        txGraph.addTransaction(1002, 1003, 3000.0);
        txGraph.addTransaction(1003, 1001, 5000.0); // Creates cycle 1001 -> 1002 -> 1003 -> 1001
        txGraph.addTransaction(1004, 1005, 150.0);
        txGraph.addTransaction(1005, 1004, 200.0); // Creates cycle 1004 -> 1005 -> 1004
        // Arbitrage path edges
        txGraph.addTransaction(1001, 1003, -50.0);
        txGraph.addTransaction(1003, 1002, -60.0);
        txGraph.addTransaction(1002, 1001, 20.0); // Net path 1001 -> 1003 -> 1002 -> 1001 has cost -50 -60 + 20 = -90 (Arbitrage!)

        // Alerts
        alertList.add(new Alert(1, "Structuring detected in Alice's transfers", 85.5, "FRAUD"));
        alertList.add(new Alert(2, "High value transfer of $120,000 from Charlie", 92.0, "HIGH_VALUE"));
        alertList.add(new Alert(3, "Failed login attempt from unfamiliar location", 45.0, "SECURITY"));
        alertList.add(new Alert(4, "Rapid account clearing on Diana's card", 78.0, "FRAUD"));

        // Audits
        auditList.add(new AuditOperation("AUD-01", 9, 11, "Auditor X"));
        auditList.add(new AuditOperation("AUD-02", 10, 12, "Auditor Y"));
        auditList.add(new AuditOperation("AUD-03", 11, 13, "Auditor Z"));
        auditList.add(new AuditOperation("AUD-04", 12, 15, "Auditor X"));
        auditList.add(new AuditOperation("AUD-05", 14, 16, "Auditor Y"));

        // Investment Assets (Fractional Knapsack)
        // Price per unit, Expected return per unit, Available units
        investmentAssets.add(new InvestmentAsset("Crypto Bundle", 100.0, 150.0, 5.0)); // Return ratio 1.5
        investmentAssets.add(new InvestmentAsset("Gold Futures", 50.0, 60.0, 10.0));   // Return ratio 1.2
        investmentAssets.add(new InvestmentAsset("Treasury Bonds", 200.0, 210.0, 2.0)); // Return ratio 1.05
        investmentAssets.add(new InvestmentAsset("Real Estate REIT", 300.0, 450.0, 4.0));// Return ratio 1.5

        // Portfolio Assets (0/1 Knapsack)
        // Cost, Expected return
        portfolioAssets.add(new PortfolioAsset("Asset-A (High Yield Tech)", 10, 60));
        portfolioAssets.add(new PortfolioAsset("Asset-B (Green Energy)", 20, 100));
        portfolioAssets.add(new PortfolioAsset("Asset-C (Blue Chip Equities)", 30, 120));
        portfolioAssets.add(new PortfolioAsset("Asset-D (Emerging Markets)", 15, 80));

        // Settlement Tasks
        settlementTasks.add(new SettlementTask("TASK-1", "Fetch transaction logs", 10));
        settlementTasks.add(new SettlementTask("TASK-2", "Perform fraud verification", 30));
        settlementTasks.add(new SettlementTask("TASK-3", "Calculate account interest rates", 15));
        settlementTasks.add(new SettlementTask("TASK-4", "Generate daily balance report", 20));
        settlementTasks.add(new SettlementTask("TASK-5", "Transmit financial ledger to central bank", 45));

        // Dependencies: Key task runs before Value tasks
        settlementDeps.put("TASK-1", Arrays.asList("TASK-2", "TASK-3"));
        settlementDeps.put("TASK-2", Arrays.asList("TASK-4"));
        settlementDeps.put("TASK-3", Arrays.asList("TASK-4"));
        settlementDeps.put("TASK-4", Arrays.asList("TASK-5"));
    }

    private static void runAutomatedDemo() {
        System.out.println("\n=======================================================");
        System.out.println("      STARTING FINPULSE AUTOMATED SYSTEM DIAGNOSTICS");
        System.out.println("=======================================================");

        // --- Module 1: Trees & Balanced Search ---
        System.out.println("\n[MODULE 1] Balanced Search Structures (BST & AVL)");
        System.out.println("1. Accounts Sorted in BST:");
        for (Account a : accountBST.getInorderList()) {
            System.out.println("   " + a);
        }
        System.out.println("2. Searching Account 1003 in BST:");
        Account searchAcc = accountBST.search(1003);
        System.out.println("   Found: " + (searchAcc != null ? searchAcc : "NULL"));

        System.out.println("3. AVL Balanced Transactions Database (Inorder by TransactionID):");
        for (Transaction t : transactionAVL.getInorderList()) {
            System.out.println("   " + t);
        }

        // --- Module 2: Range Queries & Multiway Trees ---
        System.out.println("\n[MODULE 2] Range Query Structures & Multiway Trees");
        System.out.println("1. Searching Transaction 90003 in B-Tree (M-way Tree):");
        Transaction searchTx = transactionBTree.search(90003L);
        System.out.println("   Found: " + (searchTx != null ? searchTx : "NULL"));

        // Segment Tree
        double[] amounts = new double[transactionList.size()];
        for (int i = 0; i < transactionList.size(); i++) {
            amounts[i] = transactionList.get(i).getAmount();
        }
        SegmentTree segTree = new SegmentTree(amounts);
        System.out.println("2. Segment Tree Range Query (Sum of Transaction amounts indices 1 to 4):");
        System.out.println("   Transactions index 1 to 4: " + transactionList.get(1).getAmount() + ", " +
                transactionList.get(2).getAmount() + ", " + transactionList.get(3).getAmount() + ", " + transactionList.get(4).getAmount());
        System.out.format("   Segment Tree Query Sum: $%.2f\n", segTree.query(1, 4));

        // Fenwick Tree
        FenwickTree fenTree = new FenwickTree(amounts.length);
        for (int i = 0; i < amounts.length; i++) {
            fenTree.update(i, amounts[i]);
        }
        System.out.println("3. Fenwick Tree Dynamic Cumulative Prefix sums:");
        System.out.format("   Cumulative sum up to index 3: $%.2f\n", fenTree.query(3));
        System.out.format("   Cumulative range sum [2, 5]: $%.2f\n", fenTree.queryRange(2, 5));

        // --- Module 3: Graph Algorithms for Financial Networks ---
        System.out.println("\n[MODULE 3] Financial Transaction Network & Graph Diagnostics");
        System.out.println(txGraph);

        System.out.println("1. BFS Connectivity Search (Hops from 1001 to 1003):");
        List<Integer> pathBfs = BFS.findSeparationPath(txGraph, 1001, 1003);
        System.out.println("   Separation Path: " + pathBfs);

        System.out.println("2. DFS Fraud Circular Transfer Loop Detection:");
        List<List<Integer>> loops = DFS.detectSuspiciousLoops(txGraph);
        for (List<Integer> loop : loops) {
            System.out.println("   SUSPICIOUS TRANSFER LOOP: " + loop);
        }

        System.out.println("3. Kruskal's MST (Optimal Transaction Backbone connecting all vertices):");
        List<TransactionGraph.Edge> mst = KruskalMST.computeMST(txGraph);
        double totalMst = 0;
        for (TransactionGraph.Edge edge : mst) {
            System.out.println("   Connected: " + edge);
            totalMst += edge.getAmount();
        }
        System.out.format("   Total Backbone Spanning Cost: $%.2f\n", totalMst);

        // --- Module 4: Shortest Path Optimization ---
        System.out.println("\n[MODULE 4] Shortest Paths & Scheduling Optimizations");
        System.out.println("1. Dijkstra Cheapest Route (1001 to 1002):");
        Dijkstra.DijkstraResult dijkstraRes = Dijkstra.findShortestPath(txGraph, 1001, 1002);
        System.out.println("   " + dijkstraRes);

        System.out.println("2. Bellman-Ford Arbitrage Loop Detection:");
        BellmanFord.ArbitrageOpportunity arbitrage = BellmanFord.detectArbitrage(txGraph, 1001);
        System.out.println("   " + arbitrage);

        System.out.println("3. Floyd-Warshall All-Pairs Cheapest Route Costs:");
        FloydWarshall.FloydWarshallResult fwRes = FloydWarshall.computeAllPairs(txGraph);
        fwRes.printMatrix();

        System.out.println("4. Topological Sort Settlement Scheduler:");
        List<SettlementTask> topoSchedule = TopologicalSort.scheduleSettlements(settlementTasks, settlementDeps);
        int totalTime = 0;
        for (SettlementTask t : topoSchedule) {
            System.out.println("   Scheduled: " + t);
            totalTime += t.getEstimatedDurationMinutes();
        }
        System.out.println("   Total schedule duration: " + totalTime + " minutes.");

        // --- Module 5: Sorting & Data Ranking ---
        System.out.println("\n[MODULE 5] Advanced Sorting & Data Ranking");
        System.out.println("1. Merge Sort - Transactions by Timestamp (Stable):");
        List<Transaction> mergeSortList = new ArrayList<>(transactionList);
        MergeSort.sort(mergeSortList);
        for (Transaction t : mergeSortList) {
            System.out.println("   " + t);
        }

        System.out.println("2. Quick Sort - Account Credit Score Ranking (Descending):");
        List<Account> quickSortList = new ArrayList<>(accountList);
        QuickSort.sort(quickSortList);
        int rank = 1;
        for (Account a : quickSortList) {
            System.out.println("   Rank #" + (rank++) + ": " + a.getOwnerName() + " (Credit Score: " + a.getCreditScore() + ")");
        }

        System.out.println("3. Heap Sort - Fraud Risk Alerts Priority:");
        List<Alert> heapSortList = new ArrayList<>(alertList);
        HeapSort.sort(heapSortList);
        for (Alert al : heapSortList) {
            System.out.println("   High Risk Alert -> " + al);
        }

        System.out.println("4. Radix Sort - Transaction ID Sorting (LSD):");
        long[] txIds = new long[transactionList.size()];
        for (int i = 0; i < transactionList.size(); i++) {
            txIds[i] = transactionList.get(i).getTransactionId();
        }
        System.out.println("   Before Radix Sort: " + Arrays.toString(txIds));
        RadixSort.sort(txIds);
        System.out.println("   After Radix Sort:  " + Arrays.toString(txIds));

        // --- Module 6: Greedy & Dynamic Programming ---
        System.out.println("\n[MODULE 6] Decision Making (Greedy & Dynamic Programming)");
        System.out.println("1. Greedy Audit Scheduling (Activity Selection - non-overlapping):");
        List<AuditOperation> scheduledAudits = ActivitySelection.scheduleAudits(auditList);
        for (AuditOperation audit : scheduledAudits) {
            System.out.println("   " + audit);
        }

        System.out.println("2. Greedy Fractional Investment Portfolio Optimization:");
        double investmentBudget = 500.0;
        List<FractionalKnapsack.Allocation> allocations = FractionalKnapsack.optimizeAllocation(investmentAssets, investmentBudget);
        double totalRet = 0;
        for (FractionalKnapsack.Allocation alloc : allocations) {
            System.out.println("   " + alloc);
            totalRet += alloc.getExpectedReturn();
        }
        System.out.format("   Total Expected Profit: $%.2f under budget $%.2f\n", totalRet, investmentBudget);

        System.out.println("3. DP 0/1 Discrete Portfolio Optimization:");
        int portfolioBudget = 40;
        Knapsack01.PortfolioResult portfolioRes = Knapsack01.optimizePortfolio(portfolioAssets, portfolioBudget);
        System.out.println("   " + portfolioRes);

        System.out.println("4. DP Levenshtein Edit Distance and LCS for document matches:");
        String descriptionA = "Alice transfered rent payment to Bob Jones";
        String descriptionB = "Alice sent payment for rent to Bob J.";
        int dist = StringDistance.computeEditDistance(descriptionA, descriptionB);
        String lcs = StringDistance.computeLCS(descriptionA, descriptionB);
        System.out.println("   Doc A: \"" + descriptionA + "\"");
        System.out.println("   Doc B: \"" + descriptionB + "\"");
        System.out.println("   Levenshtein Edit Distance (Cost): " + dist);
        System.out.println("   Longest Common Subsequence (LCS): \"" + lcs + "\"");

        System.out.println("\n=======================================================");
        System.out.println("      AUTOMATED SYSTEM DIAGNOSTICS COMPLETED SUCCESS");
        System.out.println("=======================================================");
    }

    private static void manageAccounts(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Customer Accounts Manager (BST) ---");
            System.out.println("1. Add New Account");
            System.out.println("2. Search Account by ID");
            System.out.println("3. Delete Account");
            System.out.println("4. List All Accounts (Sorted Report)");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option (1-5): ");

            String choiceStr = scanner.nextLine();
            int subChoice = -1;
            try {
                subChoice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                // keep -1
            }

            switch (subChoice) {
                case 1:
                    try {
                        System.out.print("Enter Account Number (Int): ");
                        int accNo = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Owner Name: ");
                        String name = scanner.nextLine();
                        System.out.print("Enter Initial Balance: ");
                        double bal = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter Credit Score: ");
                        double score = Double.parseDouble(scanner.nextLine());

                        Account newAcc = new Account(accNo, name, bal, score);
                        accountBST.insert(newAcc);
                        accountList.add(newAcc);
                        txGraph.addAccount(accNo);
                        System.out.println("Account successfully added!");
                    } catch (Exception e) {
                        System.out.println("Error adding account: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter Account Number to search: ");
                        int searchNo = Integer.parseInt(scanner.nextLine());
                        Account acc = accountBST.search(searchNo);
                        if (acc != null) {
                            System.out.println("Found Account: " + acc);
                        } else {
                            System.out.println("Account not found.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Enter Account Number to delete: ");
                        int delNo = Integer.parseInt(scanner.nextLine());
                        accountBST.delete(delNo);
                        // Also remove from account list
                        accountList.removeIf(a -> a.getAccountNumber() == delNo);
                        System.out.println("Account deleted from BST database.");
                    } catch (Exception e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.println("Accounts in Sorted Order:");
                    for (Account a : accountBST.getInorderList()) {
                        System.out.println("  " + a);
                    }
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void manageTransactions(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Transaction Database & Range Queries ---");
            System.out.println("1. Add Transaction Record (AVL & BTree)");
            System.out.println("2. Search Transaction by ID (BTree)");
            System.out.println("3. List Transactions (Sorted by AVL)");
            System.out.println("4. Segment Tree Range Sum Query");
            System.out.println("5. Fenwick Tree Prefix Query");
            System.out.println("6. Back to Main Menu");
            System.out.print("Choose option (1-6): ");

            String choiceStr = scanner.nextLine();
            int subChoice = -1;
            try {
                subChoice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                // keep -1
            }

            switch (subChoice) {
                case 1:
                    try {
                        System.out.print("Enter Transaction ID (Long): ");
                        long txId = Long.parseLong(scanner.nextLine());
                        System.out.print("Enter From Account: ");
                        int from = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter To Account: ");
                        int to = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Amount: ");
                        double amount = Double.parseDouble(scanner.nextLine());
                        System.out.print("Enter Time Index (Long): ");
                        long time = Long.parseLong(scanner.nextLine());
                        System.out.print("Enter Description: ");
                        String desc = scanner.nextLine();

                        Transaction newTx = new Transaction(txId, from, to, amount, time, desc);
                        transactionAVL.insert(newTx);
                        transactionBTree.insert(newTx);
                        transactionList.add(newTx);
                        txGraph.addTransaction(from, to, amount);
                        System.out.println("Transaction added to AVL & BTree database!");
                    } catch (Exception e) {
                        System.out.println("Error adding transaction: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter Transaction ID: ");
                        long sId = Long.parseLong(scanner.nextLine());
                        Transaction tx = transactionBTree.search(sId);
                        if (tx != null) {
                            System.out.println("Found in BTree index: " + tx);
                        } else {
                            System.out.println("Transaction not found.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Transactions sorted via AVL Tree:");
                    for (Transaction t : transactionAVL.getInorderList()) {
                        System.out.println("  " + t);
                    }
                    break;
                case 4:
                    // Range Sum Query via Segment Tree
                    double[] arr = new double[transactionList.size()];
                    for (int i = 0; i < arr.length; i++) {
                        arr[i] = transactionList.get(i).getAmount();
                    }
                    SegmentTree sTree = new SegmentTree(arr);
                    System.out.println("Current transaction indices range from 0 to " + (arr.length - 1));
                    System.out.println("Values: " + Arrays.toString(arr));
                    try {
                        System.out.print("Enter start index: ");
                        int start = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter end index: ");
                        int end = Integer.parseInt(scanner.nextLine());
                        System.out.format("Range total amount: $%.2f\n", sTree.query(start, end));
                    } catch (Exception e) {
                        System.out.println("Invalid query range: " + e.getMessage());
                    }
                    break;
                case 5:
                    // Prefix Query via Fenwick Tree
                    double[] arrF = new double[transactionList.size()];
                    for (int i = 0; i < arrF.length; i++) {
                        arrF[i] = transactionList.get(i).getAmount();
                    }
                    FenwickTree fTree = new FenwickTree(arrF.length);
                    for (int i = 0; i < arrF.length; i++) {
                        fTree.update(i, arrF[i]);
                    }
                    System.out.println("Current transaction indices range from 0 to " + (arrF.length - 1));
                    try {
                        System.out.print("Enter cumulative index to sum to: ");
                        int idx = Integer.parseInt(scanner.nextLine());
                        System.out.format("Cumulative prefix sum: $%.2f\n", fTree.query(idx));
                    } catch (Exception e) {
                        System.out.println("Invalid index: " + e.getMessage());
                    }
                    break;
                case 6:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void manageGraph(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Graph Networks & Suspicious Loops ---");
            System.out.println("1. Display Entire Transaction Network");
            System.out.println("2. BFS Path Connectivity (Account Hops)");
            System.out.println("3. DFS Money Transfer Cycle Detection (Fraud Alerts)");
            System.out.println("4. Minimum Spanning Tree (Backbone Network)");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option (1-5): ");

            String choiceStr = scanner.nextLine();
            int subChoice = -1;
            try {
                subChoice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                // keep -1
            }

            switch (subChoice) {
                case 1:
                    System.out.println(txGraph);
                    break;
                case 2:
                    try {
                        System.out.print("Enter Source Account: ");
                        int src = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Destination Account: ");
                        int dst = Integer.parseInt(scanner.nextLine());
                        List<Integer> path = BFS.findSeparationPath(txGraph, src, dst);
                        if (!path.isEmpty()) {
                            System.out.println("Connected! Route (BFS): " + path);
                            System.out.println("Degrees of separation: " + (path.size() - 1));
                        } else {
                            System.out.println("No direct or indirect transfers found between these accounts.");
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid inputs: " + e.getMessage());
                    }
                    break;
                case 3:
                    System.out.println("Running DFS Circular Loop Detection...");
                    List<List<Integer>> loops = DFS.detectSuspiciousLoops(txGraph);
                    if (loops.isEmpty()) {
                        System.out.println("No transfer loops detected in the system.");
                    } else {
                        System.out.println("Suspicious circular transaction loop patterns found:");
                        for (List<Integer> loop : loops) {
                            System.out.println("  * Cycle: " + loop);
                        }
                    }
                    break;
                case 4:
                    System.out.println("Generating Minimum Spanning Tree (Kruskal's Algorithm):");
                    List<TransactionGraph.Edge> mst = KruskalMST.computeMST(txGraph);
                    double sum = 0.0;
                    for (TransactionGraph.Edge edge : mst) {
                        System.out.println("  * " + edge);
                        sum += edge.getAmount();
                    }
                    System.out.format("Total MST Spanning cost: $%.2f\n", sum);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void manageRouting(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Transfer Routing & Settlement ---");
            System.out.println("1. Dijkstra Minimum Cost Path");
            System.out.println("2. Bellman-Ford Arbitrage Loop Detection");
            System.out.println("3. Floyd-Warshall All-Pairs Route matrix");
            System.out.println("4. Settlement Topological Sort Schedule");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option (1-5): ");

            String choiceStr = scanner.nextLine();
            int subChoice = -1;
            try {
                subChoice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                // keep -1
            }

            switch (subChoice) {
                case 1:
                    try {
                        System.out.print("Enter Source Account: ");
                        int src = Integer.parseInt(scanner.nextLine());
                        System.out.print("Enter Target Account: ");
                        int dest = Integer.parseInt(scanner.nextLine());
                        Dijkstra.DijkstraResult res = Dijkstra.findShortestPath(txGraph, src, dest);
                        if (res.getPath().isEmpty()) {
                            System.out.println("No valid path exists between these accounts.");
                        } else {
                            System.out.println("Dijkstra Shortest Path Result:");
                            System.out.println("  " + res);
                        }
                    } catch (Exception e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter starting account for Bellman-Ford: ");
                        int start = Integer.parseInt(scanner.nextLine());
                        BellmanFord.ArbitrageOpportunity arb = BellmanFord.detectArbitrage(txGraph, start);
                        System.out.println("Arbitrage Detection:");
                        System.out.println("  " + arb);
                    } catch (Exception e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    }
                    break;
                case 3:
                    FloydWarshall.FloydWarshallResult fw = FloydWarshall.computeAllPairs(txGraph);
                    fw.printMatrix();
                    break;
                case 4:
                    System.out.println("Scheduling settlement tasks Topological Sort:");
                    try {
                        List<SettlementTask> schedule = TopologicalSort.scheduleSettlements(settlementTasks, settlementDeps);
                        int total = 0;
                        for (SettlementTask task : schedule) {
                            System.out.println("  -> " + task);
                            total += task.getEstimatedDurationMinutes();
                        }
                        System.out.println("Total duration: " + total + " minutes.");
                    } catch (Exception e) {
                        System.out.println("Failed scheduling: " + e.getMessage());
                    }
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void manageSorting(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Financial Records Sorting & Ranking ---");
            System.out.println("1. Merge Sort (Stable: Transactions by Timestamp)");
            System.out.println("2. Quick Sort (Rank Accounts by Credit Score)");
            System.out.println("3. Heap Sort (Prioritize Fraud Alerts by Risk Score)");
            System.out.println("4. Radix Sort (Sort Numeric Transaction IDs)");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option (1-5): ");

            String choiceStr = scanner.nextLine();
            int subChoice = -1;
            try {
                subChoice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                // keep -1
            }

            switch (subChoice) {
                case 1:
                    List<Transaction> mList = new ArrayList<>(transactionList);
                    System.out.println("Before Merge Sort (Transaction Timestamp order):");
                    for (Transaction t : mList) {
                        System.out.println("  " + t);
                    }
                    MergeSort.sort(mList);
                    System.out.println("\nAfter Merge Sort:");
                    for (Transaction t : mList) {
                        System.out.println("  " + t);
                    }
                    break;
                case 2:
                    List<Account> qList = new ArrayList<>(accountList);
                    System.out.println("Before Quick Sort (Accounts by Credit Score):");
                    for (Account a : qList) {
                        System.out.println("  " + a);
                    }
                    QuickSort.sort(qList);
                    System.out.println("\nAfter Quick Sort (Descending Ranking):");
                    for (Account a : qList) {
                        System.out.println("  " + a);
                    }
                    break;
                case 3:
                    List<Alert> hList = new ArrayList<>(alertList);
                    System.out.println("Before Heap Sort (Alerts by Risk Score):");
                    for (Alert a : hList) {
                        System.out.println("  " + a);
                    }
                    HeapSort.sort(hList);
                    System.out.println("\nAfter Heap Sort (Priority Order):");
                    for (Alert a : hList) {
                        System.out.println("  " + a);
                    }
                    break;
                case 4:
                    long[] ids = new long[transactionList.size()];
                    for (int i = 0; i < ids.length; i++) {
                        ids[i] = transactionList.get(i).getTransactionId();
                    }
                    System.out.println("Before Radix Sort IDs: " + Arrays.toString(ids));
                    RadixSort.sort(ids);
                    System.out.println("After Radix Sort IDs:  " + Arrays.toString(ids));
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void manageOptimizations(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Portfolio & Audit Optimization ---");
            System.out.println("1. Audit Operations Schedule (Activity Selection)");
            System.out.println("2. Fractional Investment allocation (Fractional Knapsack)");
            System.out.println("3. Discrete Asset Portfolio selection (0/1 Knapsack)");
            System.out.println("4. Document similarity verification (Edit Distance & LCS)");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose option (1-5): ");

            String choiceStr = scanner.nextLine();
            int subChoice = -1;
            try {
                subChoice = Integer.parseInt(choiceStr);
            } catch (NumberFormatException e) {
                // keep -1
            }

            switch (subChoice) {
                case 1:
                    System.out.println("Audit schedule using Greedy selection (maximum non-overlapping):");
                    List<AuditOperation> audits = ActivitySelection.scheduleAudits(auditList);
                    for (AuditOperation op : audits) {
                        System.out.println("  " + op);
                    }
                    break;
                case 2:
                    try {
                        System.out.print("Enter your investment budget (Double): ");
                        double budg = Double.parseDouble(scanner.nextLine());
                        List<FractionalKnapsack.Allocation> allocs = FractionalKnapsack.optimizeAllocation(investmentAssets, budg);
                        double profit = 0;
                        for (FractionalKnapsack.Allocation alloc : allocs) {
                            System.out.println("  " + alloc);
                            profit += alloc.getExpectedReturn();
                        }
                        System.out.format("Total Returns: $%.2f on Budget $%.2f\n", profit, budg);
                    } catch (Exception e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    }
                    break;
                case 3:
                    try {
                        System.out.print("Enter discrete portfolio budget (Integer): ");
                        int budg = Integer.parseInt(scanner.nextLine());
                        Knapsack01.PortfolioResult res = Knapsack01.optimizePortfolio(portfolioAssets, budg);
                        System.out.println("Selected Portfolio assets:");
                        System.out.println("  " + res);
                    } catch (Exception e) {
                        System.out.println("Invalid input: " + e.getMessage());
                    }
                    break;
                case 4:
                    System.out.print("Enter Document Description 1: ");
                    String s1 = scanner.nextLine();
                    System.out.print("Enter Document Description 2: ");
                    String s2 = scanner.nextLine();
                    int dist = StringDistance.computeEditDistance(s1, s2);
                    String lcs = StringDistance.computeLCS(s1, s2);
                    System.out.println("DP Matching Results:");
                    System.out.println("  Levenshtein Distance: " + dist);
                    System.out.println("  LCS: \"" + lcs + "\"");
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
