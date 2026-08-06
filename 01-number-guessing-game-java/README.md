# Number Guessing Game

A console-based Java game where the user tries to guess a randomly generated number between 1 and 100, with hints after every guess.

---

## Sample Output

<img width="540" height="637" alt="Sample console output" src="https://github.com/user-attachments/assets/5be5423f-fa60-4a4c-9a1d-6e6f715aacf6"/>

---

## Features

- **Random number generation** — different number every game
- **Hint system** — tells you if guess is too high or too low
- **Attempt counter** — tracks how many guesses you took
- **Input validation** — handles invalid inputs gracefully
- **Modular design** — clean separation of methods

---

## Tech & Concepts Used

| Concept | Applied |
|--------|---------|
| Java Fundamentals | Variables, loops, conditionals |
| Random Class | Secret number generation |
| Functions / Methods | Modular code structure |
| Input Validation | Scanner with hasNextInt() |
| Constants | MIN_NUMBER and MAX_NUMBER |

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
git clone https://github.com/mahnoor-shahbaz-se/number-guessing-game-java.git
```

**Step 3 — Go into the project folder**
```bash
cd number-guessing-game-java
```

**Step 4 — Compile the program**
```bash
javac NumberGuessingGame.java
```
No output means it worked — that's expected.

**Step 5 — Run the program**
```bash
java NumberGuessingGame
```
Try to guess the number in as few attempts as possible.

---

## Future Improvements

- [ ] Difficulty levels — Easy (1-50), Medium (1-100), Hard (1-500)
- [ ] Score system based on number of attempts
- [ ] Timer-based challenge mode
- [ ] GUI version using Java Swing

---

## Author

**Mahnoor Shahbaz**
[LinkedIn](https://www.linkedin.com/in/mahnoor-shahbaz-se/) &nbsp;|&nbsp; [Email](mailto:mahnoorshahbaz86@gmail.com)
