# JavaFX Online Voting System

A clean, simple, and user-friendly **online voting system** built using **JavaFX**.  
This project supports **Admin** and **Voter** roles, persistent data storage using local files, and a minimal, neatly designed UI.

Perfect for learning JavaFX, file handling, event-driven UI, and clean application structure.

---

## 🚀 Features

### 🗳️ **Voter Features**
- Enter a unique voter ID (ensures one vote per user)
- View list of candidates
- Cast a vote with one click
- Protected from double voting
- Confirmation messages for every action

### 👨‍💼 **Admin Features**
- Password-protected admin panel (`admin123`)
- Add new candidates
- Refresh and view live vote counts
- Reset votes and voter list
- Persistent data stored in plain text files

### 🎨 **UI Highlights**
- Clean JavaFX layout (VBox / HBox)
- Clear navigation (Back, Submit, Vote buttons)
- Responsive and minimal design
- Easy for interviewers and students to understand

---

## 🛠 Tech Stack

- **Java 17+**
- **JavaFX SDK (controls + fxml modules)**
- **File-based Persistence**
- **Object-Oriented Design (Model + Storage + App layers)**
- **IntelliJ IDEA**

---

## 📁 Project Structure

VotingFX/
├── src/
│ ├── app/
│ │ └── VotingApp.java
│ ├── model/
│ │ └── Candidate.java
│ └── storage/
│ └── DataStore.java
├── data/
│ ├── candidates.txt
│ └── users_voted.txt
└── README.md

python
Copy code

### `candidates.txt`
Stores all candidates in the format:
id|name|votes

yaml
Copy code

### `users_voted.txt`
Stores all voter IDs to prevent multiple votes.

---

## ▶ How to Run the Project

### **1️⃣ Install JavaFX**
Download JavaFX SDK:
https://gluonhq.com/products/javafx/

css
Copy code

Extract it to:
C:\javafx-sdk

yaml
Copy code

---

### **2️⃣ Add JavaFX to IntelliJ VM Options**

Run Configuration → Modify Options → Add VM Options

Paste:

--module-path "C:\javafx-sdk\lib" --add-modules javafx.controls,javafx.fxml

yaml
Copy code

---

### **3️⃣ Run the Application**

Run:
VotingApp.java

yaml
Copy code

The JavaFX window opens with **Admin** and **Voter** options.

---

## 🧪 Demo Usage

### ✔ Admin Login
Password: `admin123`

Admin can:
- Add candidates  
- View vote results  
- Reset everything  

---

### ✔ Voter Flow

1. Enter voter ID (e.g., `voter01`)
2. Select a candidate
3. Click **Vote**
4. Confirmation message appears

Voting twice with same ID shows:
You have already voted

yaml
Copy code

---

## 📸 Screenshots (add after running)

- Admin Dashboard  
- Add Candidate Window  
- Voter Screen  
- Vote Confirmation Popup  
- Results Dashboard

---

## 💡 What You Learn From This Project

- JavaFX layout design (VBox/HBox/Scene/Stage)
- Handling button events + UI updates
- Persistent storage using text files
- Preventing duplicate actions (double voting)
- Clean code organization (MVC-style structure)
- Professional project setup using IntelliJ + GitHub

---

## 📄 License
This project is open-source and free to use.

---

## 👤 Author

**Sai Jashwanth**  
Java Developer | Student | Tech Enthusiast

---
