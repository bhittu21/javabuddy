
<div align="center">

# ⚙️ JavaBuddy

### A Cross-Platform System Maintenance Toolkit Built with Java

**One console. Multiple system maintenance operations. Practical Java programming.**

<p>
  <img src="https://img.shields.io/badge/Java-25-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 25">
  <img src="https://img.shields.io/badge/Build-Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white" alt="Maven">
  <img src="https://img.shields.io/badge/Platform-Windows%20%7C%20macOS-0078D6?style=for-the-badge&logo=windows&logoColor=white" alt="Platform">
  <img src="https://img.shields.io/badge/Interface-Console-2EA44F?style=for-the-badge" alt="Console Application">
</p>

<p>
  <a href="#-overview">Overview</a> •
  <a href="#-features">Features</a> •
  <a href="#-architecture">Architecture</a> •
  <a href="#-installation--setup">Installation</a> •
  <a href="#-java-concepts-demonstrated">Java Concepts</a>
</p>

**Developed by SpiderX**

[GitHub Repository](https://github.com/bhittu21/javabuddy)

</div>

---

## 📑 Table of Contents

- [Overview](#-overview)
- [Project Objectives](#-project-objectives)
- [Features](#-features)
- [Architecture](#-architecture)
- [Application Workflow](#-application-workflow)
- [Project Structure](#-project-structure)
- [Installation & Setup](#-installation--setup)
- [Platform Support](#-platform-support)
- [Safety & Responsible Maintenance](#-safety--responsible-maintenance)
- [Java Concepts Demonstrated](#-java-concepts-demonstrated)
- [Technologies Used](#-technologies-used)
- [Testing & Verification](#-testing--verification)
- [Limitations](#-limitations)
- [Future Improvements](#-future-improvements)
- [Project Team](#-project-team)
- [Acknowledgements](#-acknowledgements)

---

## 📌 Overview

**JavaBuddy** is a Java-based, cross-platform system maintenance toolkit designed for Windows and macOS.

It combines selected system information and maintenance operations into one simple, menu-driven console application.

Normally, users need different system utilities or terminal commands for tasks such as:

- Checking operating system information.
- Monitoring memory usage.
- Cleaning temporary files.
- Flushing the DNS cache.
- Inspecting running processes.
- Checking available disk space.

JavaBuddy brings these selected operations together through a single Java application.

The application uses Java's built-in APIs wherever possible and executes predefined native operating system commands when necessary.

Beyond its maintenance functionality, JavaBuddy is also an academic project demonstrating practical Java programming concepts, including Object-Oriented Programming, exception handling, multithreading, and system-level interaction.

> **Project Type:** Academic Java Course Project  
> **Application Type:** Console-Based System Utility  
> **Supported Platforms:** Windows and macOS  
> **Java Version:** Java 25

---

## 🎯 Project Objectives

JavaBuddy was developed with three primary objectives.

### 1. Simplify System Maintenance

Bring selected maintenance operations into one application instead of requiring users to switch between different system tools.

### 2. Apply Practical Java Programming

Demonstrate how Java programming concepts can be used to build a functional application.

### 3. Maintain Responsible System Operations

Implement controlled maintenance operations with limited cleanup scope, file eligibility checks, and user confirmation.

---

## ✨ Features

JavaBuddy provides several system information, monitoring, and maintenance capabilities.

### 🖥️ 1. System Information

Displays essential information about the current operating environment.

**Information includes:**

- Operating system name.
- Operating system version.
- System architecture.
- Installed Java version.
- Available CPU processor cores.

**Implementation:** Java System Properties and Runtime APIs.

### 🧠 2. Memory Monitoring

Provides information about Java Virtual Machine memory and available physical memory.

**Capabilities include:**

- JVM heap memory information.
- Memory usage monitoring.
- Available physical-memory information where supported.

This feature helps demonstrate the relationship between Java applications and runtime memory management.

### 🧹 3. Temporary File Cleanup

Identifies eligible old files inside Java's temporary directory.

**How it works:**

1. Scans the immediate Java temporary directory.
2. Identifies regular files older than 24 hours.
3. Excludes directories and symbolic links.
4. Displays eligible files for review.
5. Allows the user to confirm cleanup.

The cleanup operation does not recursively delete directories.

### 🌐 4. DNS Cache Flush

Provides an option to flush the operating system's DNS cache.

DNS caching temporarily stores domain-name resolution information.

Flushing the cache can help resolve certain DNS-related issues.

JavaBuddy executes the predefined native command appropriate for the detected operating system.

### 📋 5. Process Management & Inspection

Displays information about currently running system processes.

**Capabilities include:**

- Listing running processes.
- Inspecting process information.
- Using Java's process-management APIs.

**Implementation:** `ProcessHandle` and related Java APIs.

### 💽 6. Disk Information

Displays information about mounted disk storage.

**Information includes:**

- Mounted file stores.
- Available disk space.
- Total disk capacity.
- Storage information where accessible.

**Implementation:** Java NIO filesystem APIs.

### 🛠️ 7. Windows System File Checker (SFC)

Provides an option to launch Windows System File Checker.

SFC is a Windows utility used to scan and repair protected Windows system files.

**How it works:**

- Launches the predefined SFC command.
- Requires user confirmation.
- May require administrator privileges.

**Platform:** Windows only.

### ⏱️ 8. Scheduled Cleanup

Provides background cleanup scanning at a fixed interval.

**Implementation includes:**

- Background thread execution.
- Periodic cleanup scanning.
- Thread interruption.
- A volatile stop flag.

This feature demonstrates practical multithreading in Java.

### ♻️ 9. JVM & Garbage Collection Demonstration

Demonstrates Java Virtual Machine memory behavior.

**Capabilities include:**

- Displaying JVM heap usage.
- Explaining garbage collection.
- Demonstrating garbage-collection requests.

This feature connects Java runtime concepts with practical application behavior.

---

## 🏗️ Architecture

JavaBuddy follows a simple, modular architecture.

All application classes are organized inside a single Java package:

`javabuddy`

### Application Architecture

```mermaid
flowchart TD
    A["Main.java<br/>Application Entry Point"]
    B["OSDetector<br/>Operating System Detection"]
    C["ConsoleMenu<br/>User Interaction"]
    D["Action Classes<br/>Selected Operations"]
    E["Java APIs<br/>System Information"]
    F["Native OS Commands<br/>Platform Operations"]
    G["Console Output<br/>Results and Status"]

    A --> B
    B --> C
    C --> D
    D --> E
    D --> F
    E --> G
    F --> G
```

### Component Responsibilities

| Component | Responsibility |
|---|---|
| `Main.java` | Starts and initializes the application. |
| `OSDetector` | Identifies the current operating system. |
| `ConsoleMenu` | Displays available operations and handles user choices. |
| Action Classes | Execute individual maintenance operations. |
| Java APIs | Provide system information and runtime functionality. |
| Native Commands | Perform platform-specific operations where required. |

### Design Principles

- Simple class organization.
- Separation of responsibilities.
- Reusable action components.
- Operating-system detection.
- Controlled execution of system commands.
- Console-based interaction.

The project uses an existing Maven structure without a graphical user interface or declared third-party application dependencies.

---

## 🔄 Application Workflow

JavaBuddy follows five main steps.

| Step | Operation | Description |
|---|---|---|
| 01 | Launch | `Main.java` starts the application. |
| 02 | Detect | `OSDetector` identifies Windows or macOS. |
| 03 | Choose | `ConsoleMenu` displays supported operations. |
| 04 | Execute | The selected action uses Java APIs or predefined native commands. |
| 05 | Review | Results and operation status appear in the console. |

### Workflow Diagram

```mermaid
flowchart TD
    A([Start JavaBuddy])
    B[Detect Operating System]
    C[Display Console Menu]
    D{User Selection}
    E[Execute Selected Action]
    F[Display Result]
    G{Continue?}
    H([Exit Application])

    A --> B
    B --> C
    C --> D
    D --> E
    E --> F
    F --> G
    G -->|Yes| C
    G -->|No| H
```

Destructive operations require explicit user confirmation before execution.

---

## 📁 Project Structure

JavaBuddy follows the standard Maven directory structure.

```text
javabuddy/
│
├── pom.xml
│
├── README.md
│
└── src/
    │
    └── main/
        │
        └── java/
            │
            └── javabuddy/
                │
                ├── Main.java
                ├── OSDetector.java
                ├── ConsoleMenu.java
                │
                └── Action Classes
```

### Directory Explanation

| Path | Purpose |
|---|---|
| `pom.xml` | Maven project configuration and Java compiler settings. |
| `src/main/java/` | Contains the main Java source code. |
| `javabuddy/` | Main application package. |
| `Main.java` | Application entry point. |
| `OSDetector.java` | Operating system detection. |
| `ConsoleMenu.java` | Console-based user interaction. |
| Action Classes | Individual system maintenance operations. |

The diagram provides a simplified architectural view. Refer to the source directory for the complete list of implementation classes.

---

## 🚀 Installation & Setup

Follow these instructions to run JavaBuddy locally.

### Prerequisites

Make sure the following software is installed:

| Software | Requirement |
|---|---|
| Java Development Kit | JDK 25 |
| Java Compiler | Included with JDK |
| Apache Maven | Installed and configured |
| Operating System | Windows or macOS |
| IDE (Optional) | NetBeans, IntelliJ IDEA, or VS Code |

### Step 1 — Verify Java Installation

Open your terminal or command prompt.

Check the installed Java version:

```bash
java -version
```

Check the Java compiler:

```bash
javac -version
```

Check Maven:

```bash
mvn -version
```

JavaBuddy uses Java 25 as its configured compilation target.

### Step 2 — Clone the Repository

Clone the project from GitHub.

```bash
git clone https://github.com/bhittu21/javabuddy.git
```

Navigate into the project directory:

```bash
cd javabuddy
```

### Step 3 — Compile the Project

Run the following Maven command:

```bash
mvn clean compile
```

Maven will clean previous build output and compile the Java source files.

### Step 4 — Run JavaBuddy

Start the application using:

```bash
mvn compile exec:java -Dexec.mainClass=javabuddy.Main
```

Alternatively, open the project in NetBeans and run:

```text
Main.java
```

### Step 5 — Start Using JavaBuddy

Once the application starts:

1. The operating system is detected.
2. The console menu is displayed.
3. Select an available operation.
4. Follow the application instructions.
5. Review the displayed results.

> **Note:** Some operations depend on operating-system permissions. Windows SFC may require administrator privileges. Do not run the entire application with elevated privileges unless necessary.

---

## 🪟 Platform Support

JavaBuddy is designed to support Windows and macOS.

The application adapts its available operations based on the detected operating system.

### Windows

Supported capabilities include:

- System information.
- Memory monitoring.
- Temporary file cleanup.
- DNS cache flushing.
- Process inspection.
- Disk information.
- Windows System File Checker.

**Important:** Windows SFC may require administrator privileges.

### macOS

Supported capabilities include:

- System information.
- Memory pressure information.
- Temporary file cleanup.
- DNS cache flushing.
- Process inspection.
- Disk information.

Windows SFC is not applicable to macOS.

### Platform Comparison

| Feature | Windows | macOS |
|---|:---:|:---:|
| System Information | ✅ | ✅ |
| Memory Monitoring | ✅ | ✅ |
| Temporary Cleanup | ✅ | ✅ |
| DNS Flush | ✅ | ✅ |
| Process View | ✅ | ✅ |
| Disk Information | ✅ | ✅ |
| Windows SFC | ✅ | N/A |
| Scheduled Cleanup | Supported | Supported |
| JVM Demonstration | Supported | Supported |

Native command availability and required permissions must be verified on each platform.

---

## 🛡️ Safety & Responsible Maintenance

System maintenance operations require careful handling.

JavaBuddy follows a limited-scope approach to reduce the risk of unintended changes.

### 1. Limited Cleanup Scope

Cleanup scans only the immediate Java temporary directory.

It does not recursively delete folders.

### 2. File Age Filter

Only regular files older than 24 hours are eligible for cleanup.

This prevents newly created temporary files from being included.

### 3. Symbolic Link Protection

Symbolic links and directories are excluded from cleanup.

### 4. User Confirmation

Manual cleanup and scheduled cleanup require confirmation before automatic deletion is enabled.

### 5. No Automatic Administrator Elevation

JavaBuddy does not automatically request administrator privileges.

### 6. Predefined Native Commands

The application executes only predefined native commands.

It does not provide arbitrary command execution through user input.

### 7. Error Handling

Permission failures and locked files are reported or skipped.

> **Safety Reminder:** Always review eligible files before confirming deletion. The application is designed for controlled maintenance, not unrestricted filesystem cleanup.

---

## ☕ Java Concepts Demonstrated

One of the main academic objectives of JavaBuddy is demonstrating practical Java programming concepts.

The project incorporates several topics from the Java programming syllabus.

### 1. Object-Oriented Programming (OOP)

| Concept | Application |
|---|---|
| Encapsulation | Organizing data and behavior within classes. |
| Inheritance | Reusing behavior through class relationships. |
| Polymorphism | Supporting different implementations through common types. |
| Abstraction | Hiding implementation details behind abstract structures. |
| Interfaces | Defining contracts for application actions. |

### 2. Core Java

The project demonstrates:

- Constructors.
- `this` keyword.
- `static` and `final`.
- Arrays and Scanner input.
- String handling.
- Class and object organization.

### 3. Exception Handling

JavaBuddy uses exception-handling mechanisms to manage operational failures.

Concepts include:

- Checked exceptions.
- `try-catch`.
- `throw` and `throws`.
- Custom exceptions.
- Exception propagation.

### 4. Multithreading

Scheduled cleanup demonstrates background execution.

Concepts include:

- Thread creation.
- Background execution.
- Thread interruption.
- Volatile stop flags.
- Controlled thread termination.

### 5. Runtime & System APIs

JavaBuddy interacts with the operating system through Java APIs.

| API | Purpose |
|---|---|
| `ProcessBuilder` | Starts predefined native system commands. |
| `ProcessHandle` | Inspects running processes. |
| Java NIO | Accesses filesystem and disk information. |
| `Runtime` | Provides JVM runtime information. |
| `System` | Accesses system properties and runtime information. |

These implementations demonstrate how Java can interact with the underlying operating environment.

---

## 🧪 Testing & Verification

Reliability is important when working with system maintenance operations.

The project identifies several testing priorities.

### Build Verification

- Compile the project after development milestones.
- Verify successful application startup.
- Check runtime behavior.

### System Command Verification

- Test native command availability.
- Check command exit codes.
- Verify permission requirements.
- Handle unavailable system information.

### Cleanup Verification

- Verify the correct temporary directory.
- Confirm the 24-hour eligibility filter.
- Ensure directories and symbolic links are excluded.
- Review cleanup behavior on Windows and macOS.

### Multithreading Verification

- Confirm scheduled cleanup starts correctly.
- Verify background scanning.
- Test thread interruption.
- Confirm correct behavior during application exit.

**Testing Note:** These are the project's verification priorities. They should not be interpreted as a claim that every platform or test scenario has already passed.

---

## ⚠️ Limitations

JavaBuddy is an academic Minimum Viable Product (MVP).

It demonstrates selected system maintenance operations through a Java console application.

However, it is not designed to replace professional system utilities.

### What JavaBuddy Is

- A Java-based system maintenance toolkit.
- A cross-platform academic project.
- A practical demonstration of Java concepts.
- A collection of selected maintenance operations.

### What JavaBuddy Is Not

- A replacement for Windows Disk Cleanup.
- A replacement for macOS Disk Utility.
- A professional system optimizer.
- A guaranteed computer performance enhancement tool.

Its functionality depends on operating-system support, permissions, and native command availability.

---

## 🔮 Future Improvements

JavaBuddy provides a foundation for further development.

Potential improvements include:

- [ ] Add automated testing for platform-specific operations.
- [ ] Improve error reporting and command execution logs.
- [ ] Add detailed cleanup summaries.
- [ ] Expand system diagnostics.
- [ ] Improve scheduler configuration and status reporting.
- [ ] Improve platform compatibility handling.
- [ ] Consider a graphical user interface.

These are potential future enhancements, not currently advertised features.

---

## 👥 Project Team

JavaBuddy was developed as a collaborative academic project.

| Team Member | Contribution |
|---|---|
| **Arnob** | Project overview and architecture presentation. |
| **Yeamin Emon** | Workflow, Java concepts, and technical presentation. |
| **Abir** | Project demonstration and presentation coordination. |

### Project Information

| Detail | Information |
|---|---|
| Project Name | JavaBuddy |
| Project Category | Java Course Project |
| Application Type | Console-Based Application |
| Programming Language | Java |
| Build System | Apache Maven |
| Target Platforms | Windows and macOS |
| Package | `javabuddy` |
| Entry Point | `javabuddy.Main` |

---

## 🤝 Contributing

Suggestions and improvements are welcome.

If you want to contribute:

1. Fork the repository.
2. Create a new feature branch.
3. Implement your changes.
4. Test the application.
5. Submit a pull request.

For major changes, consider opening an issue first to discuss the proposed improvement.

---

## 👨‍💻 Author & Repository

**Built by SpiderX**

GitHub: [@bhittu21](https://github.com/bhittu21)

Project Repository:

[github.com/bhittu21/javabuddy](https://github.com/bhittu21/javabuddy)

---

<div align="center">

## ⚙️ JavaBuddy

### Bringing Java Concepts Into Practice.

**Build. Verify. Demonstrate.**

Made with Java by SpiderX.

</div>
