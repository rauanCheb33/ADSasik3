# 📊 Sorting and Searching Algorithm Analysis System

## 📌 Project Overview

This project implements and compares fundamental sorting and searching algorithms in Java.
The goal is to analyze their performance using execution time and understand how algorithm efficiency changes with input size and data type.

---

## ⚙️ Selected Algorithms

### 🔹 Basic Sorting Algorithm

**Bubble Sort**

* Compares adjacent elements and swaps them if needed
* Time Complexity: O(n²)

### 🔹 Advanced Sorting Algorithm

**Quick Sort**

* Divides the array using a pivot and recursively sorts subarrays
* Time Complexity: O(n log n) (average)

### 🔹 Searching Algorithm

**Binary Search**

* Searches in a sorted array by dividing it in half
* Time Complexity: O(log n)

---

## 🧠 Purpose of the Experiment

* Compare performance of sorting algorithms
* Measure execution time using `System.nanoTime()`
* Analyze behavior on different input sizes
* Understand impact of sorted vs unsorted data

---

## 🧪 Experimental Setup

Arrays used:

* Small: 10 elements
* Medium: 100 elements
* Large: 1000 elements

Input types:

* Random arrays
* Sorted arrays

---

## 📈 Results Summary

### 🔹 Sorting Performance

* **Quick Sort** performed significantly faster than Bubble Sort on medium and large arrays
* **Bubble Sort** is acceptable only for very small datasets

### 🔹 Effect of Input Size

* As array size increases, Bubble Sort becomes much slower
* Quick Sort scales efficiently with larger data

### 🔹 Sorted vs Unsorted Data

* Bubble Sort performs slightly better on nearly sorted arrays
* Quick Sort remains consistently fast regardless of order

### 🔹 Searching Performance

* Binary Search is extremely fast due to O(log n) complexity
* Requires a **sorted array** to function correctly

---

## ❓ Analysis Answers

### ✔ Which sorting algorithm is faster? Why?

Quick Sort is faster because it uses divide-and-conquer and has O(n log n) complexity, while Bubble Sort has O(n²).

### ✔ How does performance change with input size?

Performance difference increases as the array size grows. Inefficient algorithms become much slower.

### ✔ How does sorted vs unsorted data affect performance?

* Bubble Sort improves slightly on sorted data
* Quick Sort is not heavily affected

### ✔ Do results match Big-O expectations?

Yes, the experimental results match theoretical time complexity.

### ✔ Which searching algorithm is more efficient?

Binary Search is more efficient because it reduces the search space by half each step.

### ✔ Why does Binary Search require a sorted array?

Because it relies on order to decide which half of the array to discard.

---

## 📸 Screenshots

(Add screenshots here)

* Program output
* Different runs with various array sizes

---

## 💡 Reflection

Through this project, I learned how different algorithms behave in practice and how their theoretical complexities affect real execution time. Quick Sort proved to be much more efficient than Bubble Sort, especially for large datasets.

One key insight was that even though algorithms have theoretical complexities, actual performance can vary depending on input data. Implementing and testing these algorithms improved my understanding of efficiency and Java programming.

---

## 📁 Project Structure

```
assignment2-sorting-searching/
├── src/
│   ├── Sorter.java
│   ├── Searcher.java
│   ├── Experiment.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   └── results/
├── README.md
└── .gitignore
```

---

## 🚀 How to Run

1. Compile the project:

```
javac Main.java
```

2. Run the program:

```
java Main
```

---

## ✅ Conclusion

This project demonstrates the importance of choosing efficient algorithms.
Quick Sort and Binary Search significantly outperform simpler approaches when working with large datasets.
