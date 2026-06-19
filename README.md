# TrackIt — Task Management System (CLI)

An **admin-side CLI panel** for managing projects and tasks — inspired by tools like Jira.  
Demonstrates OOP principles and three core design patterns: **Factory**, **State**, and **Observer**.

> **This is the admin panel only.** There is no assignee-facing UI. The admin assigns tasks, reviews responses (assumed to be done externally), and drives the task lifecycle forward.

---

## Workflow

```
Admin creates project & task
        │
        ▼
Admin assigns task to a user
   (User is notified automatically via Observer pattern)
        │
        ▼
   [Assignee does work — external to this system]
        │
        ├── Admin NOT satisfied?
        │       └── Add a comment (feedback/request changes)
        │               └── Assignee improves (assumed)
        │                       └── Loop back ↑
        │
        └── Admin satisfied?
                └── Update status to next state
                        TODO → IN_PROGRESS → IN_REVIEW → DONE
```

**Key rules enforced by the system:**
- Status transitions are **strictly linear** — no skipping or going backward
- `DONE` is the **terminal state** — no further transitions allowed
- Invalid transitions throw an `InvalidStateTransitionException`

---

## How to Build & Run

```powershell
# Compile (Windows PowerShell)
javac -d bin -sourcepath src (Get-ChildItem -Path src -Recurse -Filter "*.java" | Select-Object -ExpandProperty FullName)

# Run
java -cp bin cli.TaskManagementApplication
```

```bash
# Compile (Linux/Mac)
javac -d bin -sourcepath src $(find src -name "*.java")

# Run
java -cp bin cli.TaskManagementApplication
```

---

## Features (Admin Panel)

| Menu Option | Action |
|---|---|
| 1 | Create User |
| 2 | Create Project |
| 3 | Create Task (Bug / Feature / Story) |
| 4 | Assign Task to User |
| 5 | Update Task Status *(move forward in lifecycle)* |
| 6 | Add Comment *(request changes / give feedback)* |
| 7 | View All Projects |
| 8 | View Tasks by Project |
| 9 | Search Tasks (by Assignee / Status / Priority) |
| 10 | Delete Task |
| 11 | View All Users |
| 12 | View Comments on a Task |

---

## Task Lifecycle

```
TODO  ──►  IN_PROGRESS  ──►  IN_REVIEW  ──►  DONE
 ✗ skip       ✗ backward       ✗ backward      (terminal)
```

---

## Design Patterns

### Factory Pattern — `factory/TaskFactory.java`
Task creation is delegated to a factory. Clients never use `new BugTask()` directly.  
Supports: `BugTask`, `FeatureTask`, `StoryTask` — easily extensible for `EpicTask`, `ResearchTask`, etc.

### State Pattern — `state/`
Each lifecycle stage is its own class (`TodoState`, `InProgressState`, `InReviewState`, `DoneState`).  
State logic is **encapsulated** — no if-else chains. Invalid transitions throw `InvalidStateTransitionException`.

### Observer Pattern — `observer/`
When a task's status changes, the assigned user is **automatically notified** through:
- `UserNotificationObserver` — in-app console notification
- `EmailNotificationObserver` — simulated email dispatch

Observers are registered/de-registered automatically when a task is assigned/reassigned.

---

## Package Structure

```
src/
├── cli/        TaskManagementApplication.java   ← Entry point
├── factory/    TaskFactory.java
├── model/      Task (abstract), BugTask, FeatureTask, StoryTask
│               User, Project, Comment
│   └── enums/  Priority, TaskStatus, TaskType
├── observer/   Observer, UserNotificationObserver, EmailNotificationObserver
├── repository/ UserRepository, ProjectRepository, TaskRepository
├── service/    UserService, ProjectService, TaskService
└── state/      TaskState, TodoState, InProgressState, InReviewState,
                DoneState, InvalidStateTransitionException
```
