# Student Grade Calculator

A console-based Java application that takes student marks, calculates average, assigns a grade and displays a formatted result report.

---

## Sample Output

<img width="506" height="544" alt="Sample console output" src="https://github.com/user-attachments/assets/22c0854d-df96-475c-b994-037655aa5b7f" />

---

## Features

- **Single student report** — detailed result for one student
- **Input validation** — marks enforced between 0 and 100
- **Auto calculation** — total, average, grade and remarks
- **Formatted report** — clean aligned result card
- **Pass/Fail status** — clearly shown at the bottom

---

## Grading Criteria

| Average | Grade | Remarks |
|---------|-------|---------|
| 90 - 100 | A+ | Outstanding |
| 80 - 89  | A  | Excellent |
| 70 - 79  | B  | Good |
| 60 - 69  | C  | Satisfactory |
| 50 - 59  | D  | Needs Improvement |
| Below 50 | F  | Fail |

---

## Tech & Concepts Used

| Concept | Applied |
|--------|---------|
| Java Fundamentals | Variables, loops, conditionals |
| Functions / Methods | Modular code structure |
| Input Validation | While loops + Scanner |
| String Formatting | padRight for aligned output |
| Switch Statement | Grade to remarks conversion |

---

## How to Run

**Step 1 — Install Java (one time only)**
1. Go to [java.com/en/download](https://www.java.com/en/download/)
2. Click **Download Java**
3. Install it like any normal program (Next → Next → Finish)
4. Restart your computer after installing

**Step 2 — Download the project**

Open Command Prompt (search CMD in Windows search bar) and run:
```bash
git clone https://github.com/mahnoor-shahbaz-se/student-grade-calculator-java.git
```

**Step 3 — Go into the project folder**
```bash
cd student-grade-calculator-java
```

**Step 4 — Compile the program**
```bash
javac StudentGradeCalculator.java
```
No output means it worked — that's expected.

**Step 5 — Run the program**
```bash
java StudentGradeCalculator
```
Enter the student name, number of subjects, and marks when prompted.

---

## Future Improvements

- [ ] Multiple student record system
- [ ] GUI version using Java Swing
- [ ] Database integration for saving records
- [ ] Report card generation as PDF
- [ ] Grade analytics dashboard

---

## Author

**Mahnoor Shahbaz**
[LinkedIn](https://www.linkedin.com/in/mahnoor-shahbaz-se/) &nbsp;|&nbsp; [Email](mailto:mahnoorshahbaz86@gmail.com) &nbsp;|&nbsp; [GitHub](https://github.com/mahnoor-shahbaz-se)
