<div align="center">

# Linux Process Creation, Execution and Termination

**Process Lifecycle · Linux System Calls · Parent-Child Synchronization**

![C](https://img.shields.io/badge/C-Systems_Programming-A8B9CC?style=for-the-badge&logo=c)
![Linux](https://img.shields.io/badge/Linux-Process_Management-FCC624?style=for-the-badge&logo=linux)

[Portfolio](../../../README.md) • [OSSP](../../README.md) • [Projects](../README.md)

</div>

---

## 📖 Project Overview

An academic systems programming project exploring how Linux creates and manages processes through system calls.

The intended implementation connects operating system theory with C programming in a Linux environment.

## 🏗️ Conceptual Process Lifecycle

```mermaid
flowchart TD
    A[Parent Process] --> B["fork()"]
    B --> C[Parent Continues]
    B --> D[Child Process]
    C --> E["waitpid()"]
    D --> F["exec()"]
    F --> G[Program Execution]
    G --> H[Process Termination]
    H --> I[Exit Status]
    I --> E
    E --> J[Parent Resumes]
```

This represents the intended project design, not a verified standalone implementation.

## 🧠 System Calls

| Operation | Purpose |
|---|---|
| fork() | Create a child process |
| exec() family | Replace the current process image |
| waitpid() | Wait for a specified child |
| exit() | Terminate the process |
| getpid() | Retrieve the current process ID |
| getppid() | Retrieve the parent process ID |

## 🎯 Course Integration

| Course Outcome | Concepts |
|---|---|
| CO-1: OS as a Service Layer | Kernel services, shell and system calls |
| CO-2: Processes and Process Control | Process creation, execution and synchronization |

## 📂 Academic Documentation

- [Original Project README](./readme.md)
- [Project Abstract](./OSSP_Abstract.pdf)

## 💻 Related Practical Implementation

The separate Week 12 skill exercise implements four concurrent child processes using fork(), waitpid(), exit-status checks and execution timing.

[Explore Week 12 Source Code](../../Skill-Exercises/Skill-Week-12/)

## 📌 Implementation Status

Standalone project source is not currently included. The Week 12 demonstration is a separate implementation and does not provide an automatic restart mechanism.

## 📚 References

[fork](https://man7.org/linux/man-pages/man2/fork.2.html) · [waitpid](https://man7.org/linux/man-pages/man2/waitpid.2.html) · [Ubuntu WSL](https://documentation.ubuntu.com/wsl/)

---

[← Projects](../README.md) • [OSSP](../../README.md)
