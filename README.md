# TrackIt — Task Management System (CLI)

A command-line Task Management System in Java demonstrating OOP principles and three core design patterns: **Factory**, **State**, and **Observer**.

---

## How to Build & Run

```bash
# Compile
javac -d bin -sourcepath src $(find src -name "*.java")

# Windows (PowerShell)
javac -d bin -sourcepath src (Get-ChildItem -Path src -Recurse -Filter "*.java" | Select-Object -ExpandProperty FullName)

# Run
java -cp bin cli.TaskManagementApplication
```

---

## Features

| Menu Option | Action |
|---|---|
| 1 | Create User |
| 2 | Create Project |
| 3 | Create Task (Bug / Feature / Story) |
| 4 | Assign Task to User |
| 5 | Update Task Status |
| 6 | Add Comment to Task |
| 7 | View All Projects |
| 8 | View Tasks by Project |
| 9 | Search Tasks (by Assignee / Status / Priority) |
| 10 | Delete Task |
| 11 | View All Users |
| 12 | View Comments on a Task |

---

## Design Patterns

### Factory Pattern — `factory/TaskFactory.java`
Creates `BugTask`, `FeatureTask`, or `StoryTask` without the client directly using `new`.

### State Pattern — `state/`
Enforces the strict lifecycle:  `TODO` → `IN_PROGRESS` → `IN_REVIEW` → `DONE`.  
Invalid transitions throw `InvalidStateTransitionException`.

### Observer Pattern — `observer/`
When a task status changes, all registered observers are notified:
- `UserNotificationObserver` — prints an in-app notification.
- `EmailNotificationObserver` — simulates sending an email.

---

## Package Structure

```
src/
├── cli/        TaskManagementApplication.java
├── factory/    TaskFactory.java
├── model/      Task, BugTask, FeatureTask, StoryTask, User, Project, Comment
│   └── enums/  Priority, TaskStatus, TaskType
├── observer/   Observer, UserNotificationObserver, EmailNotificationObserver
├── repository/ UserRepository, ProjectRepository, TaskRepository
├── service/    UserService, ProjectService, TaskService
└── state/      TaskState, TodoState, InProgressState, InReviewState, DoneState
                InvalidStateTransitionException
```
