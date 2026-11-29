# Student Management System

A console-based core Java application for managing student records. Built as an AI-assisted learning project.

## Features
- Add, list, search, update and delete records by unique ID.
- Calculate grades from marks and validate input.
- Persist records in a local tab-separated file (`students.tsv`).

## Run (JDK 11 or newer)

```sh
javac Main.java
java Main
```

## Concepts
Classes and objects, ArrayList, linear search, exception handling, file I/O and CRUD operations.

## Limitations
Single-user console application; no database or authentication. Search takes O(n) time. A failed disk write may leave unsaved changes in memory. Grades use illustrative thresholds, not university rules.
