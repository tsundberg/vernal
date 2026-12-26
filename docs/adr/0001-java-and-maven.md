# ADR 0001: Java and Maven

- Date: 2026-12-26
- Status: accepted

## Context

I have used Varar with Go in quill, and I want to try it on Java. Vernal is a
small program that I run once a year, so the build has to work after a year
without attention.

## Decision

Java 25, built with Maven through the wrapper. I run Vernal from the source on
my own machine. I didn't consider any other language, since trying Varar on
Java was the point.

Rejected:

- Gradle. I use it in tage and thinkcode.se, but I trust an old Maven build more
  to still work a year later.

## Consequences

- You need a JDK 25 to run Vernal. The wrapper downloads Maven.
- There is no jar to distribute and no installer to maintain.
- Maven and the dependencies have fixed versions in the project. Upgrading them
  is a deliberate chore.
