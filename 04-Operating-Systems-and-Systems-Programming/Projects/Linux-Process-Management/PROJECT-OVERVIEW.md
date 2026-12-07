<div align="center">

# Linux Process Management

**Operating Systems | Linux Systems Programming**

![C](https://img.shields.io/badge/C-A8B9CC?style=for-the-badge&logo=c&logoColor=black)
![Linux](https://img.shields.io/badge/Linux-FCC624?style=for-the-badge&logo=linux&logoColor=black)
![Ubuntu](https://img.shields.io/badge/Ubuntu-E95420?style=for-the-badge&logo=ubuntu&logoColor=white)

[Portfolio Home](../../../README.md) •
[OSSP](../../README.md) •
[Projects](../README.md)

</div>

---

## Overview

An academic project exploring Linux process management and
the interaction between applications and the operating system
through process-related system calls.

The original project documentation focuses on process creation,
execution and termination.

## Project Objectives

- Understand the Linux process lifecycle.
- Explore parent-child process relationships.
- Study process creation and execution through system calls.
- Understand process synchronization and termination.
- Develop familiarity with Linux systems programming.

## Conceptual Process Lifecycle

    Parent Process
          |
        fork()
          |
    +-----+------+
    |            |
    v            v
    Parent       Child
    Process      Process
    |            |
    waitpid()    exec()
    |            |
    |         Execution
    |            |
    |          exit()
    |            |
    +------------+
          |
          v
    Parent Continues

This diagram represents the intended process-management concepts,
not a verified implementation of the standalone project.

## System Calls

| System Call | Purpose |
|---|---|
| fork() | Create a child process |
| exec() family | Replace the current process image |
| waitpid() | Wait for a specified child process |
| exit() | Terminate a process |
| getpid() | Retrieve the current process ID |
| getppid() | Retrieve the parent process ID |

## Technology Stack

| Technology | Purpose |
|---|---|
| C | Systems programming |
| Linux | Operating system environment |
| Ubuntu / WSL | Development environment |
| GCC | C compilation |
| Make | Build automation |

## Project Documentation

- [Original Project README](./readme.md)
- [Project Abstract](./OSSP_Abstract.pdf)

## Related Practical Implementation

The Week 12 skill exercise contains a separate C implementation
demonstrating multiple child processes and parent-child synchronization.

The available source uses fork, waitpid and execution timing.

[Explore Week 12 Implementation](../../Skill-Exercises/Skill-Week-12/)

### Running the Week 12 Exercise

Open the Week 12 exercise directory in a Linux or WSL terminal.

    mkdir -p bin
    make
    make run

The bin directory is created locally because compiled binaries
are excluded from this portfolio.

## Project Status

The original project documentation is preserved.

Standalone project source code is not currently available in
the inspected materials. The related Week 12 implementation
is maintained separately as a skill exercise.

Execution has not been independently verified.

## Learning Resources

- [Linux Manual Pages](https://man7.org/linux/man-pages/)
- [fork System Call](https://man7.org/linux/man-pages/man2/fork.2.html)
- [waitpid System Call](https://man7.org/linux/man-pages/man2/waitpid.2.html)
- [Operating Systems: Three Easy Pieces](https://pages.cs.wisc.edu/~remzi/OSTEP/)
- [Ubuntu on WSL](https://documentation.ubuntu.com/wsl/)

---

[Back to OSSP](../../README.md) | [Portfolio Home](../../../README.md)
