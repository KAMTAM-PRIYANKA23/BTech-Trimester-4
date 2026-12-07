<div align="center">

# Operating Systems and Systems Programming

**Linux · Kernel Services · Process Management · Systems Programming**

![C](https://img.shields.io/badge/C-A8B9CC?style=for-the-badge&logo=c&logoColor=black)
![Linux](https://img.shields.io/badge/Linux-FCC624?style=for-the-badge&logo=linux&logoColor=black)
![Ubuntu](https://img.shields.io/badge/Ubuntu-E95420?style=for-the-badge&logo=ubuntu&logoColor=white)

[Portfolio](../README.md) • [Practicals](./Practicals/) • [Skill Exercises](./Skill-Exercises/) • [Projects](./Projects/)

</div>

---

## 📖 Overview

Explores how applications interact with operating system services through Linux commands, system calls and C-based process management.

## 🧠 Core Technical Concepts

| Concept | Technical Significance |
|---|---|
| User and Kernel Space | Separation of application execution and privileged operations |
| System Calls | Interface between applications and kernel services |
| Process Creation | Creating child processes using fork() |
| Process Execution | Replacing process images using the exec family |
| Process Identification | Understanding PID and PPID |
| Synchronization | Coordinating parent and child execution |
| Process Termination | Exit status and child process collection |
| Concurrent Execution | Managing multiple independent processes |
| Build Automation | Compiling and managing C programs using Make |

## 🏗️ OS Service Architecture

```mermaid
flowchart TD
    A[User Application] --> B[System Call Interface]
    B --> C[Linux Kernel]
    C --> D[Process Management]
    C --> E[Memory Management]
    C --> F[File and Device Management]
    D --> G[Hardware Resources]
    E --> G
    F --> G
```

The diagram illustrates the operating system as a service layer between applications and hardware.

## 💻 Academic Coursework

| Section | Focus |
|---|---|
| [Practicals](./Practicals/) | Weekly operating systems laboratory records |
| [Skill Exercises](./Skill-Exercises/) | Applied Linux systems programming |
| [Week 12 Implementation](./Skill-Exercises/Skill-Week-12/) | Concurrent child processes and execution monitoring |
| [Projects](./Projects/) | Linux process lifecycle and system call documentation |

## 🚀 Featured Implementation

### Process Pipeline and Job Management

A C program that creates four child processes, monitors their completion, checks exit status and measures execution duration.

[Explore Source and Build Instructions](./Skill-Exercises/Skill-Week-12/)

### Linux Process Management

Academic project documentation covering process creation, execution and termination. Standalone implementation is not included.

[Explore Project](./Projects/Linux-Process-Management/PROJECT-OVERVIEW.md)

## 🛠️ Technologies

<img src="https://skillicons.dev/icons?i=c,linux,ubuntu,bash" alt="Systems Programming Technologies" />

## 📚 References

[OSTEP](https://pages.cs.wisc.edu/~remzi/OSTEP/) · [Linux Manual Pages](https://man7.org/linux/man-pages/) · [GNU Make](https://www.gnu.org/software/make/manual/)

---

[← Trimester 4 Portfolio](../README.md)
