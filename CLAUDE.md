# Project: Java Web App on Open Liberty (Local / On-Prem)

## Overview
A Java web application running on WebSphere Open Liberty (the free, open-source version of WebSphere Liberty) deployed locally without containers. This is the on-prem version of the project — the containerized version lives in `../liberty_docker`.

## Tech Stack
- **Language:** Java
- **Runtime:** WebSphere Open Liberty (Open Liberty)
- **Deployment:** Local / on-prem, no containers
- **Testing:** Leverage Open Liberty's built-in testing capabilities (Liberty dev mode, MicroProfile, etc.)

## Agent Roles
This project uses three specialized agents:
- **Planner agent** — designs features, architecture decisions, and breaks work into tasks
- **Coder agent** — implements features based on the planner's output
- **Tester agent** — writes and runs tests, validates behavior using Open Liberty's testing tools

## Goals
- Learn Java web development using Open Liberty
- Understand how to structure and deploy a Java web app locally
- Use Open Liberty's dev mode for fast feedback during development
- Build a working app that can later be mirrored in the Docker version

## Notes
- Prefer simple, clear code with explanations — this is a learning project
- Open Liberty dev mode (`mvn liberty:dev` or `gradle libertyDev`) supports hot reload and automatic test running
- MicroProfile and Jakarta EE APIs are available on Open Liberty
