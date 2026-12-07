<div align="center">

# Word-Level Plagiarism Checker

**Algorithm-Based Document Similarity Analysis**

![Java](https://img.shields.io/badge/Java-17-orange?style=for-the-badge)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven)

[Portfolio Home](../../../README.md) •
[DSA3](../../README.md) •
[Projects](../README.md)

</div>

---

## Overview

A Java-based plagiarism detection project that compares a submitted
document against reference documents using string-matching algorithms,
custom data structures and similarity scoring.

The project combines core data structures and algorithms with a
Spring Boot web application, demonstrating how algorithmic concepts
can be integrated into a practical software system.

## Problem Statement

Exact text matching alone may overlook modified words, reordered
content and partially copied sentences.

This project explores multiple comparison techniques to identify
potential textual similarities beyond simple exact matching.

## Key Features

- Comparison against multiple reference documents
- TXT, PDF and DOCX text extraction using Apache Tika
- Text normalization and tokenization
- Exact substring matching
- Synonym-aware word comparison
- Similarity scoring and ranked results
- Browser-based document submission
- Command-line comparison interface

## System Architecture

    Student Document + Reference Documents
                      |
                      v
           Spring Boot REST Controller
                      |
                      v
             Apache Tika Extraction
                      |
                      v
         Text Normalization and Tokenization
                      |
                      v
         +-------------------------------+
         |       Comparison Engine       |
         |                               |
         | Rabin-Karp | LCS | Edit Distance|
         | Jaccard Similarity | Synonyms |
         +-------------------------------+
                      |
                      v
          Similarity Scoring and Ranking
                      |
                      v
              Comparison Results

## Algorithms and Data Structures

| Component | Application | Complexity |
|---|---|---|
| Rabin-Karp | Exact substring matching | Expected O(n+m), worst O(nm) |
| Longest Common Subsequence | Sequence similarity | O(nm) time and space |
| Edit Distance | Approximate word matching | O(nm) time and space |
| Jaccard Similarity | Word-set overlap | Depends on set operations |
| Custom Hash Table | Word and synonym lookup | Depends on collisions |
| Custom Linked List | Dynamic data storage | O(1) append |
| Custom Max Heap | Ranking comparison results | O(log n) heap operations |

Here, n and m represent the lengths of the compared inputs
for the string-matching algorithms.

## Similarity Scoring

The comparison engine combines synonym-adjusted Jaccard similarity
and Longest Common Subsequence similarity.

    Similarity = 0.4 × Adjusted Jaccard + 0.6 × LCS Ratio

Additional heuristic rules are used during match classification.

## Technology Stack

<div align="center">

<img src="https://skillicons.dev/icons?i=java,spring,maven,html,css,js" alt="Technology Stack" />

</div>

| Technology | Purpose |
|---|---|
| Java 17 | Algorithms and application logic |
| Spring Boot | REST API and web application |
| Apache Tika | Document text extraction |
| Maven | Dependency management and builds |
| HTML, CSS, JavaScript | Browser interface |

## Source Code

| Component | Location |
|---|---|
| Algorithms | [Algorithms](./src/main/java/plagiarism/algorithms/) |
| Data structures | [Data Structures](./src/main/java/plagiarism/datastructures/) |
| Detection engine | [Engine](./src/main/java/engine/) |
| Similarity scoring | [Similarity](./src/main/java/plagiarism/similarity/) |
| REST controllers | [Controllers](./src/main/java/plagiarism_web/controller/) |
| Document processing | [Services](./src/main/java/plagiarism_web/service/) |
| Web interface | [index.html](./src/main/resources/static/index.html) |
| Tests | [Test Source](./src/test/) |
| Build configuration | [pom.xml](./pom.xml) |

## Running the Application

### Prerequisites

- JDK 17
- Internet access for initial Maven dependency downloads

Open a terminal in this project directory.

Windows PowerShell:

    .\mvnw.cmd spring-boot:run

Linux:

    bash mvnw spring-boot:run

Open http://localhost:8080 if the application starts successfully
using its default port.

To run the included tests on Windows:

    .\mvnw.cmd test

## REST API

| Method | Endpoint | Purpose |
|---|---|---|
| GET | /api/status | Application status |
| GET | /api/test-engine | Engine demonstration |
| POST | /api/compare | Document comparison |

## Project Documentation

- [Project Abstract](./Documentation/Project%20Abstract.pdf)
- [Project Report](./Documentation/Project_Report.pdf)
- [Project Presentation](./Documentation/Word-Level_Plagiarism_Checker.pptx.pdf)

## Limitations

- Comparison is restricted to supplied reference documents.
- Similarity scores are heuristic indicators, not definitive proof of plagiarism.
- Synonym and approximate matching do not provide full semantic understanding.
- Dynamic programming algorithms can require substantial memory for long inputs.
- The implementation and included tests have not been independently rerun.

## Learning Resources

- [Rabin-Karp Algorithm](https://cp-algorithms.com/string/rabin-karp.html)
- [Spring Boot Documentation](https://docs.spring.io/spring-boot/)
- [Apache Tika](https://tika.apache.org/)

---

[Back to DSA3](../../README.md) | [Portfolio Home](../../../README.md)
