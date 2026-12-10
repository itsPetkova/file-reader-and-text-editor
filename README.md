# 📄 File Reader & Text Editor

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white)
![Vue.js](https://img.shields.io/badge/Vue.js-35495E?style=for-the-badge&logo=vuedotjs&logoColor=4FC08D)
![Vite](https://img.shields.io/badge/Vite-646CFF?style=for-the-badge&logo=vite&logoColor=white)

A full-stack application that allows users to upload text files and replace words or phrases using custom-defined replacement rules. Built with **Java, Spring Boot, Vue.js, and Vite**.

---

## 💡 The Backstory

This project originated as a live coding challenge during a job interview. Working under time pressure made it a challenging exercise, so I decided to revisit it independently and build it from the ground up **without AI tools**.

Rather than simply recreating the original solution, I expanded the scope from a standalone text-processing task into a full-stack application, with a Vue.js frontend communicating with a Spring Boot REST API.

The goal was not only to solve the original problem, but also to get hands-on experience building and connecting a frontend and backend.

---

## ✨ Features

- **Source File Upload:** Upload a `.txt` file containing the text to be processed.
- **Custom Replacement Rules:** Upload a second `.txt` file defining the words or phrases to replace and their corresponding replacements.
- **Automated Text Processing:** The backend reads both files and applies the replacement rules to the source text.
- **File Download:** Download the processed result directly through the frontend.

---

## 🛠️ Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java, Spring Boot |
| **Frontend** | Vue.js, TypeScript, Tailwind CSS, Vite |
| **Communication** | REST API, HTTP multipart file upload |

---

## ⚙️ How It Works

The application uses a simple client-server architecture:

1. **Select the files:** The user uploads a source text file and a replacement-rules file through the Vue.js interface.
2. **Send the request:** The frontend sends both files to the Spring Boot backend using a multipart HTTP POST request.
3. **Process the text:** The backend reads the uploaded files, parses the replacement rules, and applies them to the source text.
4. **Return the result:** The API responds with the modified text, which the frontend makes available for download.

---

## 📁 Replacement File Format

The replacement-rules file should contain one mapping per line, with the original text and its replacement separated by a semicolon. The mappings **are** case-sensitive.

For example:

```text
Bank; Stuhl
Haus; Gebäude
Guten morgen Frau Ludwig; Hallo
```

Each mapping is applied to the uploaded source document, and a new document with the mappings is made available for download in the same .txt format.

---

## 🚀 Getting Started

### Prerequisites

- Java
- Node.js and npm

### Running the Application

The application consists of two separate components:

1. Start the Spring Boot backend.
2. Start the Vue.js frontend using the Vite development server.

Once both are running, open the frontend in your browser and upload your files.

