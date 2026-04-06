# 📚 Library Management System (Java)

## 📌 Overview

This project is a CLI-based Library Management System developed using Java.
It helps manage books, users, and transactions such as issuing and returning books.

---

## 🎯 Features

### 📖 Book Management

* Add new books
* View all books
* Search books by title or author
* Track availability status

### 👤 User Management

* Register new users
* Store user details

### 🔄 Transactions

* Issue books to users
* Return books
* Track issue and due dates

### 💰 Fine Calculation (NEW 🔥)

* Automatically calculates fine for late returns
* Fine = ₹10 per day after due date
* Uses Java `LocalDate` and `ChronoUnit`

### ⚠️ Validations

* Prevent issuing unavailable books
* Handle invalid inputs

---

## 🧠 Concepts Used

* Object-Oriented Programming (OOP)
* Classes & Objects
* Encapsulation
* ArrayList (Collections Framework)
* Java Date API (`LocalDate`)
* Conditional Logic

---

## 🏗️ Project Structure

```
LibraryManagementSystem/
│
├── src/
│   ├── Book.java
│   ├── User.java
│   ├── Transaction.java
│   ├── Library.java
│   └── Main.java
```

---

## 🚀 How to Run

1. Navigate to the project folder:

```
cd src
```

2. Compile the code:

```
javac *.java
```

3. Run the program:

```
java Main
```

---

## 📸 Sample Outputs

<img width="1470" height="956" alt="Screenshot 2026-04-06 at 8 52 55 PM" src="https://github.com/user-attachments/assets/06f3a6f0-c247-4f6c-b64c-c7e170107b43" />


<img width="1470" height="956" alt="Screenshot 2026-04-06 at 8 52 59 PM" src="https://github.com/user-attachments/assets/017f2ae2-53b0-4e09-bfc5-c2886f4781a5" />

---

## 💡 Key Learnings

* Designed a real-world system using OOP principles
* Implemented modular and clean code structure
* Handled real-world scenarios like book availability and late returns
* Applied date-based logic for fine calculation

---

## 🔮 Future Improvements

* Add GUI (Java Swing / JavaFX)
* Integrate database (MySQL using JDBC)
* Add login/authentication system

---

## 🧑‍💻 Author

Muskan Keshri
