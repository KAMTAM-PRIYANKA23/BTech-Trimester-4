<div align="center">

# Word-Level Plagiarism Checker

**Algorithm-Based Document Similarity Analysis**

![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.0.8-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven)

[Portfolio](../../../README.md) • [DSA3](../../README.md) • [Projects](../README.md)

</div>

---

## 📖 Overview

A Java-based document comparison system that identifies potential textual overlap using classical string-matching algorithms, custom data structures and heuristic similarity scoring.

Supports multiple reference documents, TXT/PDF/DOCX text extraction, ranked matches and both web and command-line interfaces.

## 🏗️ System Architecture

```mermaid
flowchart TD
    A["Student + Reference Documents"] --> B["Spring Boot REST API"]
    B --> C["Apache Tika"]
    C --> D["Normalization & Tokenization"]
    D --> E["Plagiarism Engine"]
    E --> F["Rabin-Karp"]
    E --> G["Jaccard + Synonyms + Edit Distance"]
    E --> H["Longest Common Subsequence"]
    F --> I["Classification & Scoring"]
    G --> I
    H --> I
    I --> J["Custom Max Heap"]
    J --> K["Ranked Comparison Results"]
```

## 🧠 Algorithms

| Algorithm | Application | Time Complexity |
|---|---|---|
| Rabin-Karp | Exact substring matching | Expected O(n+m), worst O(nm) |
| LCS | Word-sequence similarity | O(nm) |
| Edit Distance | Approximate word matching | O(nm) |
| Jaccard | Vocabulary overlap | Depends on set operations |

Here, n and m represent the respective input lengths.

## 🧩 Custom Data Structures

| Structure | Implementation | Purpose |
|---|---|---|
| Hash Table | Separate chaining, 101 default buckets | Key-value lookup |
| Hash Set | Built on custom hash table | Unique word storage |
| Linked List | Singly linked, head and tail pointers | Tokens and document collections |
| Max Heap | Array-based binary heap | Ranking similarity results |

Linked-list append takes O(1), indexed access takes O(n), and heap extraction takes O(log n). Hash-table performance depends on collisions.

## 📊 Similarity Scoring

```text
Base Score = 0.4 × Adjusted Jaccard
           + 0.6 × LCS Ratio
```

The detector combines this score with exact-match and synonym-based classification rules.

Possible classifications:

`Exact Match` · `Possible Paraphrase` · `Reordered Words` · `Partial Similarity` · `Low / No Match`

Exact sentence matches can increase the reported similarity percentage.

## 🛠️ Technology Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=java,spring,maven,html,css,js" alt="Technology Stack" />

</div>

Java 17 · Spring Boot 4.0.8 · Apache Tika 3.2.3 · Maven

## 🔌 REST API

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/api/status` | Application status |
| GET | `/api/test-engine` | Engine connectivity |
| POST | `/api/compare` | Compare uploaded documents |

The comparison endpoint accepts multipart fields `student` and `references` (or `reference`).

Upload limits: 10 MB per file and 20 MB per request.

## ▶️ Run Locally

Requires JDK 17. Run from the project root with `documents/corpus/synonyms.txt` available.

```powershell
.\mvnw.cmd spring-boot:run
```

Open http://localhost:8080

Run the included tests:

```powershell
.\mvnw.cmd test
```

## 📂 Explore the Implementation

| Component | Source |
|---|---|
| Algorithms | [View](./src/main/java/plagiarism/algorithms/) |
| Custom Data Structures | [View](./src/main/java/plagiarism/datastructures/) |
| Detection Engine | [View](./src/main/java/plagiarism/detector/) |
| Similarity Scoring | [View](./src/main/java/plagiarism/similarity/) |
| REST Controller | [View](./src/main/java/plagiarism_web/controller/) |
| Web Interface | [View](./src/main/resources/static/index.html) |
| CLI Entry Point | [Main.java](./src/main/java/plagiarism/Main.java) |
| Tests | [View](./src/test/) |

## 📄 Project Documentation

[Abstract](./Documentation/Project%20Abstract.pdf) · [Report](./Documentation/Project_Report.pdf) · [Presentation](./Documentation/Word-Level_Plagiarism_Checker.pptx.pdf)

## Limitations

- Compares supplied references rather than searching the internet.
- Similarity scores are heuristic, not proof of plagiarism.
- Synonym matching may produce asymmetric or out-of-range scores.
- Runtime behavior and included tests have not been independently verified.

---

[← DSA3](../../README.md) • [Portfolio Home](../../../README.md)
