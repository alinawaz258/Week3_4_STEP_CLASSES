/*
Scenario: A banking application processes 10,000 daily transactions. Auditors require
transactions sorted by fee amount for compliance reviews.
Problem Statement:
Implement a fee‐sorting system that:
● Sorts transactions by fee in ascending order using Bubble Sort (for small batches
≤ 100).
● Sorts by fee + timestamp using Insertion Sort (for medium batches 100–1,000).
● Handles duplicates (stable sort required).
● Flags high‐fee outliers (> $50).
Concepts Covered:
● Bubble Sort: adjacent swaps, early termination.
● Insertion Sort: building sorted subarray, shift operations.
● Time complexity: O(n2) analysis, best/worst cases.
● Stability in sorting.
Hints:
● Use ArrayList<Transaction> with fee and timestamp.
● Bubble: nested loops, compare i and i+1, swap if needed.
● Insertion: for each element, shift larger ones right.
● Count passes/swaps for optimization.
Use Cases:
● Citi transaction audit reports.
● Fraud detection by fee patterns.
● Compliance fee threshold analysis.
Sample Input/Output:
Input transactions:
id1, fee=10.5, ts=10:00
id2, fee=25.0, ts=09:30
id3, fee=5.0, ts=10:15
BubbleSort (fees): [id3:5.0, id1:10.5, id2:25.0] // 3 passes, 2 swaps
InsertionSort (fee+ts): [id2:25.0@09:30, id3:5.0@10:15, id1:10.5@10:00]
High-fee outliers: none
 */

import java.util.*;

class Transaction {
    String id;
    double fee;
    String timestamp;

    Transaction(String id, double fee, String timestamp) {
        this.id = id;
        this.fee = fee;
        this.timestamp = timestamp;
    }

    public String toString() {
        return id + ":" + fee + "@" + timestamp;
    }
}

public class TransactionFeeSorting{

    // Bubble Sort (by fee)
    static void bubbleSort(List<Transaction> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (list.get(j).fee > list.get(j + 1).fee) {
                    Collections.swap(list, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }
    }

    // Insertion Sort (fee + timestamp)
    static void insertionSort(List<Transaction> list) {
        for (int i = 1; i < list.size(); i++) {
            Transaction key = list.get(i);
            int j = i - 1;

            while (j >= 0 &&
                    (list.get(j).fee > key.fee ||
                            (list.get(j).fee == key.fee &&
                                    list.get(j).timestamp.compareTo(key.timestamp) > 0))) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, key);
        }
    }

    // High fee outliers
    static void findOutliers(List<Transaction> list) {
        for (Transaction t : list) {
            if (t.fee > 50) {
                System.out.println("Outlier: " + t);
            }
        }
    }

    public static void main(String[] args) {
        List<Transaction> list = new ArrayList<>();
        list.add(new Transaction("id1", 10.5, "10:00"));
        list.add(new Transaction("id2", 25.0, "09:30"));
        list.add(new Transaction("id3", 5.0, "10:15"));

        bubbleSort(list);
        System.out.println("Bubble Sort: " + list);

        insertionSort(list);
        System.out.println("Insertion Sort: " + list);

        findOutliers(list);
    }
}