# VoteSphere – E-Voting System

## About the Project
VoteSphere is a Java-based Electronic Voting System developed using Java Swing and the Java Collection Framework.

It provides a graphical interface for Admin, Voters, and Candidates to manage and demonstrate the electronic voting process.

## Technologies Used
- Java
- Java Swing
- Java Collection Framework
- Visual Studio Code
- JDK 27

## Main Modules

### 1. Admin Module
- Admin login
- Voter verification
- Candidate management
- Election management
- Results announcement
- Election statistics

### 2. Voter Module
- Voter registration
- Voter login
- Automatic Voter ID generation
- Vote casting
- One-vote restriction

### 3. Candidate Module
- Candidate registration
- Candidate login
- Candidate verification
- Candidate dashboard

### 4. Results Module
- Candidate-wise vote count
- Winner announcement
- Tie result announcement

## Project Structure

```text
EvotingSystem/
└── src/
    ├── Main.java
    ├── model/
    ├── service/
    ├── ui/
    └── utils/
```

## How to Run the Project

1. Download or clone this repository.
2. Extract the downloaded ZIP file.
3. Open the extracted project folder in Visual Studio Code.
4. Make sure JDK and Java Extension Pack are installed.
5. Open `src/Main.java`.
6. Run the Java application.

## Storage
This project uses Java Collections Framework for temporary data storage. Data is maintained in memory and resets when the application is closed.

## Project Purpose
This project was developed as an academic Project-Based Learning (PBL) project to demonstrate Java programming, GUI development, and collection-based data management.

## Future Enhancements
- Database integration
- Improved authentication and security
- Permanent data storage
- Web-based implementation

## Disclaimer
VoteSphere is an academic demonstration project and is not intended for conducting real-world elections.
