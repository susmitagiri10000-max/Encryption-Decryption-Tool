# 🔐 Encryption & Decryption Tool using Java GUI

A secure desktop application developed using **Java Swing** that allows users to encrypt and decrypt both **text** and **files** using **AES-GCM (Advanced Encryption Standard - Galois/Counter Mode)** with a password.

This project demonstrates secure cryptography, file handling, Java Swing GUI development, and clean object-oriented programming practices.

---

## 📌 Features

### 🔒 Text Encryption
- Encrypt plain text using AES-GCM
- Password-based encryption
- Decrypt encrypted text
- Secure authentication using AES-GCM

### 📁 File Encryption
- Encrypt any file
- Decrypt encrypted files
- Automatically creates encrypted output
- Automatically restores decrypted files

### 🎨 GUI Features
- Java Swing Desktop Interface
- Password input field
- Show / Hide Password
- Browse File
- Encrypt & Decrypt buttons
- Clear button
- Status bar
- Error dialogs
- Responsive layout

---

## 🛠 Technologies Used

- Java 17+
- Java Swing
- AES-GCM Encryption
- Java Cryptography Extension (JCE)
- PBKDF2 Password-Based Key Derivation
- Java File I/O
- Object-Oriented Programming (OOP)

---

## 📂 Project Structure

```
Encryption-Decryption-Tool-Java-GUI/
│
├── src/
│   │
│   ├── crypto/
│   │      └── AESGCMCipher.java
│   │
│   ├── service/
│   │      ├── TextEncryptionService.java
│   │      └── FileEncryptionService.java
│   │
│   ├── gui/
│   │      └── MainFrame.java
│   │
│   ├── utility/
│   │      └── FileUtility.java
│   │
│   └── main/
│          └── Main.java
│
├── sample_files/
├── encrypted_files/
├── decrypted_files/
├── outputs/
├── screenshots/
├── docs/
├── README.md
├── .gitignore
└── pom.xml
```

---

## 🚀 How to Run

### Clone the Repository

```bash
git clone https://github.com/yourusername/Encryption-Decryption-Tool-Java-GUI.git
```

---

### Open Project

Open the project using

- VS Code
- IntelliJ IDEA
- Eclipse

---

### Run

Run

```
Main.java
```

---

## 🔐 Text Encryption

1. Enter text.
2. Enter password.
3. Click **Encrypt**.
4. Copy encrypted text.
5. Click **Decrypt** to restore original text.

---

## 📁 File Encryption

1. Click **Browse File**
2. Select a file.
3. Enter password.
4. Click **Encrypt File**
5. Encrypted file will be created inside

```
encrypted_files/
```

---

## 📁 File Decryption

1. Browse an encrypted file (.enc)
2. Enter the same password
3. Click **Decrypt File**
4. Decrypted file will be stored inside

```
decrypted_files/
```

---

## 📸 Screenshots

### Home Window

```
screenshots/home.png
```

### Text Encryption

```
screenshots/text-encryption.png
```

### File Encryption

```
screenshots/file-encryption.png
```

### File Decryption

```
screenshots/file-decryption.png
```

---

## 📚 Learning Objectives

This project demonstrates:

- Java Swing GUI Development
- Java Cryptography
- AES-GCM Encryption
- Password-Based Encryption
- File Handling
- Exception Handling
- Clean Project Structure
- Object-Oriented Programming

---

## 🔒 Security Features

- AES-GCM Encryption
- Random IV Generation
- Password-Based Key Derivation
- Secure Authentication Tag
- File Encryption Support
- Secure Text Encryption

---

## 💡 Future Improvements

- Drag & Drop File Support
- Password Strength Meter
- Dark/Light Theme
- Multiple File Encryption
- Progress Bar
- Export Logs
- Recent Files
- Custom Output Folder
- File Hash Verification
- Digital Signature Support

---

## 🧪 Tested On

- Windows 10
- Windows 11
- Java 17+

---

## 👩‍💻 Developer

**Susmita Giri**

B.Tech Computer Science & Engineering

Java Developer | Software Developer | Cybersecurity Enthusiast

---

## 📄 License

This project is developed for educational and learning purposes.

Feel free to use and modify this project for learning.

---

## ⭐ If you like this project

Please consider giving this repository a ⭐ on GitHub.

It motivates future improvements.