<div align="center">

# Process Pipeline and Job Management

**Concurrent Processes · Execution Monitoring · Build Automation**

![C](https://img.shields.io/badge/C-A8B9CC?style=for-the-badge&logo=c)
![Linux](https://img.shields.io/badge/Linux-FCC624?style=for-the-badge&logo=linux)

[Portfolio](../../../README.md) • [OSSP](../../README.md) • [Skill Exercises](../README.md)

</div>

---

## 📖 Overview

A C-based demonstration of concurrent job execution using four independent Linux child processes. The parent monitors job completion, evaluates exit status and reports total execution duration.

## 🏗️ Execution Architecture

```mermaid
flowchart TD
    A[Parent Process] --> B["fork()"]
    B --> C[Job 1 - 1s]
    B --> D[Job 2 - 2s]
    B --> E[Job 3 - 3s]
    B --> F[Job 4 - 4s]
    C --> G["waitpid()"]
    D --> G
    E --> G
    F --> G
    G --> H[Exit Status Evaluation]
    H --> I[Execution Time Report]
```

## ⚙️ Implementation

| Operation | Mechanism |
|---|---|
| Child creation | fork() |
| Process identification | getpid() |
| Work simulation | sleep() |
| Parent synchronization | waitpid() |
| Exit status inspection | WIFEXITED and WEXITSTATUS |
| Timing | time() |

## 📊 Expected Execution Behavior

| Job | Simulated Duration |
|---|---:|
| Job 1 | 1 second |
| Job 2 | 2 seconds |
| Job 3 | 3 seconds |
| Job 4 | 4 seconds |

Sequential execution would require approximately 10 seconds. Concurrent execution is expected to take approximately 4 seconds, excluding overhead. These are theoretical estimates, not measured benchmarks.

## 📂 Source Files

| File | Purpose |
|---|---|
| [large_pipeline.c](./src/large_pipeline.c) | Process creation and monitoring |
| [Makefile](./Makefile) | Compilation and build automation |
| [architecture.md](./architecture.md) | Original architecture documentation |

## ▶️ Build and Run

Requires Linux or Ubuntu WSL with GCC and Make installed.

Open this exercise directory in a Linux terminal:

```bash
mkdir -p bin
make
make run
make check
```

Use `make clean` to remove the compiled executable.

## 📌 Implementation Limitations

- Demonstrates concurrent jobs, not actual Unix pipe communication.
- Does not implement exec(), signal handlers or automatic process restart.
- The final stability message is printed unconditionally.
- The return value of waitpid() is not checked.
- Runtime behavior has not been independently tested.

---

[← Skill Exercises](../README.md) • [OSSP](../../README.md)
