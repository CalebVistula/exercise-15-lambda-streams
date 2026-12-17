# Exercise 15: Lambda Expressions and Streams

**Author:** Mugisha Nkwaya Caleb  
**Student ID:** 77853  
**Group:** 5  
**Course:** Java Programming (Vistula University)  
**Lecturer:** mgr inż. Dominik Bielecki

---

## 📌 Description

### Task 1: Finding min and max in an array with lambdas and streams
- Creates a one-dimensional array of **10 random numbers from 1 to 100** with a stream: `new Random().ints(10, 1, 101).toArray()`.
- Prints the array with a **lambda expression**: `forEach(number -> System.out.print(number + " "))`.
- Finds the **largest** and **smallest** elements with streams: `Arrays.stream(numbers).max()` and `.min()`.

### Task 2: Students and streams
- **`Student`** class with three fields (`name`, `surname`, `score`), a constructor, getters and setters, and an overridden `toString()`.
- **`StudentReader`**, a separate class with the method `readStudents(fileName)`, which reads `studentsEN_1.txt` (from the Platon platform), creates a `Student` object for every line and places them in an **`ArrayList`**.
  - The file is TAB-separated (`surname`, `name`, `score`). The reader trims extra spaces, detects the file's encoding (UTF-8 or UTF-16) and skips incorrect lines instead of crashing.
- **`Main`** runs three different streams on the list:
  1. `filter(...)` + `forEach(...)` finds the students with a grade of 5 and prints them,
  2. `mapToInt(Student::getScore).average()` calculates the average of all grades,
  3. `filter(...)` + `count()` counts the students with a grade of 5.

**Results for `studentsEN_1.txt`:** 217 students loaded, average grade **3.46**, **50** students with a grade of 5.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| **Java 27** | Programming language |
| **Lambda expressions and method references** | Short functions passed to stream operations |
| **Stream API** (`IntStream`, `filter`, `forEach`, `mapToInt`, `average`, `count`, `max`, `min`) | Processing the array and the student list |
| **`java.util.Random`** | Generating random numbers as a stream |
| **`BufferedReader`, `Files`, try-with-resources** | Reading the students file and closing it automatically |
| **`ArrayList`** | Storing the `Student` objects |
| **IntelliJ IDEA, Git and GitHub** | Development environment and version control |

---

## 📂 Project Structure

```
studentsEN_1.txt               # input file (in the project root)
src
├── task1
│   └── Main.java              # random array, lambda printing, min and max
└── task2
    ├── Student.java           # name, surname, score, getters/setters, toString()
    ├── StudentReader.java     # reads the file into an ArrayList<Student>
    └── Main.java              # the three streams
```

---

## ▶️ How to Run

Open the project in IntelliJ IDEA and run `Main` in `task1` or `task2`.
Task 2 reads `studentsEN_1.txt` from the project root.

---

## 📸 Screenshots

### Task 1: Random array, printed with a lambda, with the largest and smallest elements
![Task 1](screenshots/01-task1-min-max.png)

### Task 2: Stream 1, students with a grade of 5 (beginning of the list)
![Task 2 list](screenshots/02-task2-grade-5-list.png)

### Task 2: End of the list, stream 2 (average) and stream 3 (count of grade 5)
![Task 2 average and count](screenshots/03-task2-average-count.png)
