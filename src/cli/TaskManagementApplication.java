package cli;

import model.Comment;
import model.Project;
import model.Task;
import model.User;
import model.enums.Priority;
import model.enums.TaskStatus;
import model.enums.TaskType;
import repository.ProjectRepository;
import repository.TaskRepository;
import repository.UserRepository;
import service.ProjectService;
import service.TaskService;
import service.UserService;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class TaskManagementApplication {

    private static final UserRepository userRepo = new UserRepository();
    private static final ProjectRepository projectRepo = new ProjectRepository();
    private static final TaskRepository taskRepo = new TaskRepository();

    private static final UserService userService = new UserService(userRepo);
    private static final ProjectService projectService = new ProjectService(projectRepo, taskRepo);
    private static final TaskService taskService = new TaskService(taskRepo, projectRepo, userRepo);

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        printBanner();
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();
            System.out.println();
            switch (choice) {
                case "1":  createUser();         break;
                case "2":  createProject();      break;
                case "3":  createTask();         break;
                case "4":  assignTask();         break;
                case "5":  updateTaskStatus();   break;
                case "6":  addComment();         break;
                case "7":  viewProjects();       break;
                case "8":  viewTasks();          break;
                case "9":  searchTasks();        break;
                case "10": deleteTask();         break;
                case "11": viewUsers();          break;
                case "12": viewComments();       break;
                case "0":  running = false; System.out.println("Goodbye!"); break;
                default:   System.out.println("Invalid option. Try again.");
            }
            if (running) pause();
        }
    }

    // ─── Banner & Menu ───────────────────────────────────────────────────────────

    private static void printBanner() {
        System.out.println("╔══════════════════════════════════════╗");
        System.out.println("║      TRACKIT — TASK MANAGEMENT       ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    private static void printMenu() {
        System.out.println("\n┌─────────────────────────────────────┐");
        System.out.println("│            MAIN MENU                │");
        System.out.println("├─────────────────────────────────────┤");
        System.out.println("│  1.  Create User                    │");
        System.out.println("│  2.  Create Project                 │");
        System.out.println("│  3.  Create Task                    │");
        System.out.println("│  4.  Assign Task                    │");
        System.out.println("│  5.  Update Task Status             │");
        System.out.println("│  6.  Add Comment                    │");
        System.out.println("│  7.  View Projects                  │");
        System.out.println("│  8.  View Tasks (by Project)        │");
        System.out.println("│  9.  Search Tasks                   │");
        System.out.println("│  10. Delete Task                    │");
        System.out.println("│  11. View Users                     │");
        System.out.println("│  12. View Comments (on a Task)      │");
        System.out.println("│  0.  Exit                           │");
        System.out.println("└─────────────────────────────────────┘");
        System.out.print("Enter choice: ");
    }

    // ─── Handlers ────────────────────────────────────────────────────────────────

    private static void createUser() {
        System.out.println("=== Create User ===");
        System.out.print("Name  : "); String name  = scanner.nextLine().trim();
        System.out.print("Email : "); String email = scanner.nextLine().trim();
        try {
            userService.createUser(name, email);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void createProject() {
        System.out.println("=== Create Project ===");
        System.out.print("Name        : "); String name = scanner.nextLine().trim();
        System.out.print("Description : "); String desc = scanner.nextLine().trim();
        try {
            projectService.createProject(name, desc);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void createTask() {
        System.out.println("=== Create Task ===");
        try {
            System.out.print("Project ID  : "); String projectId = scanner.nextLine().trim();
            System.out.print("Title       : "); String title = scanner.nextLine().trim();
            System.out.print("Description : "); String desc = scanner.nextLine().trim();

            System.out.println("Task Type [BUG / FEATURE / STORY]: ");
            TaskType type = TaskType.valueOf(scanner.nextLine().trim().toUpperCase());

            System.out.println("Priority [LOW / MEDIUM / HIGH / CRITICAL]: ");
            Priority priority = Priority.valueOf(scanner.nextLine().trim().toUpperCase());

            System.out.print("Due Date (yyyy-MM-dd, or press Enter to skip): ");
            String dateStr = scanner.nextLine().trim();
            LocalDate dueDate = dateStr.isEmpty() ? LocalDate.now().plusDays(7) : LocalDate.parse(dateStr);

            Map<String, Object> attrs = new HashMap<>();
            switch (type) {
                case BUG:
                    System.out.print("Severity (MINOR/MAJOR/CRITICAL)    : "); attrs.put("severity", scanner.nextLine().trim());
                    System.out.print("Steps to Reproduce                 : "); attrs.put("steps", scanner.nextLine().trim());
                    break;
                case FEATURE:
                    System.out.print("Impact (LOW/MEDIUM/HIGH)           : "); attrs.put("impact", scanner.nextLine().trim());
                    System.out.print("Acceptance Criteria                : "); attrs.put("acceptanceCriteria", scanner.nextLine().trim());
                    break;
                case STORY:
                    System.out.print("Story Points                       : ");
                    attrs.put("storyPoints", Integer.parseInt(scanner.nextLine().trim()));
                    break;
            }
            taskService.createTask(type, title, desc, priority, dueDate, projectId, attrs);
        } catch (IllegalArgumentException | DateTimeParseException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void assignTask() {
        System.out.println("=== Assign Task ===");
        System.out.print("Task ID : "); String taskId = scanner.nextLine().trim();
        System.out.print("User ID : "); String userId = scanner.nextLine().trim();
        try {
            taskService.assignTask(taskId, userId);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void updateTaskStatus() {
        System.out.println("=== Update Task Status ===");
        System.out.print("Task ID    : "); String taskId = scanner.nextLine().trim();
        try {
            Task task = taskService.getTaskById(taskId);
            System.out.println("Current status: " + task.getStatus());
            System.out.println("New Status [TODO / IN_PROGRESS / IN_REVIEW / DONE]: ");
            TaskStatus newStatus = TaskStatus.valueOf(scanner.nextLine().trim().toUpperCase());
            taskService.updateTaskStatus(taskId, newStatus);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void addComment() {
        System.out.println("=== Add Comment ===");
        System.out.print("Task ID : "); String taskId = scanner.nextLine().trim();
        System.out.print("User ID : "); String userId = scanner.nextLine().trim();
        System.out.print("Comment : "); String text   = scanner.nextLine().trim();
        try {
            taskService.addComment(taskId, userId, text);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewProjects() {
        System.out.println("=== Projects ===");
        List<Project> projects = projectService.getAllProjects();
        if (projects.isEmpty()) {
            System.out.println("No projects found.");
        } else {
            projects.forEach(p -> System.out.println("  " + p));
        }
    }

    private static void viewTasks() {
        System.out.println("=== View Tasks by Project ===");
        System.out.print("Project ID : "); String projectId = scanner.nextLine().trim();
        try {
            List<Task> tasks = taskService.getTasksByProject(projectId);
            if (tasks.isEmpty()) {
                System.out.println("No tasks in project [" + projectId + "].");
            } else {
                tasks.forEach(t -> System.out.println("  " + t));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void searchTasks() {
        System.out.println("=== Search Tasks ===");
        System.out.println("Search by: [1] Assignee  [2] Status  [3] Priority");
        System.out.print("Choice : ");
        String opt = scanner.nextLine().trim();
        List<Task> results;
        try {
            switch (opt) {
                case "1":
                    System.out.print("User ID : "); String uid = scanner.nextLine().trim();
                    results = taskService.searchByAssignee(uid);
                    break;
                case "2":
                    System.out.println("Status [TODO / IN_PROGRESS / IN_REVIEW / DONE]: ");
                    TaskStatus status = TaskStatus.valueOf(scanner.nextLine().trim().toUpperCase());
                    results = taskService.searchByStatus(status);
                    break;
                case "3":
                    System.out.println("Priority [LOW / MEDIUM / HIGH / CRITICAL]: ");
                    Priority priority = Priority.valueOf(scanner.nextLine().trim().toUpperCase());
                    results = taskService.searchByPriority(priority);
                    break;
                default:
                    System.out.println("Invalid search option."); return;
            }
            if (results.isEmpty()) {
                System.out.println("No tasks found.");
            } else {
                results.forEach(t -> System.out.println("  " + t));
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void deleteTask() {
        System.out.println("=== Delete Task ===");
        System.out.print("Task ID : "); String taskId = scanner.nextLine().trim();
        try {
            taskService.deleteTask(taskId);
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewUsers() {
        System.out.println("=== Users ===");
        List<User> users = userService.getAllUsers();
        if (users.isEmpty()) {
            System.out.println("No users found.");
        } else {
            users.forEach(u -> System.out.println("  [" + u.getId() + "] " + u));
        }
    }

    private static void viewComments() {
        System.out.println("=== View Comments ===");
        System.out.print("Task ID : "); String taskId = scanner.nextLine().trim();
        try {
            Task task = taskService.getTaskById(taskId);
            List<Comment> comments = task.getComments();
            if (comments.isEmpty()) {
                System.out.println("No comments on task [" + taskId + "].");
            } else {
                comments.forEach(c -> System.out.println("  " + c));
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // ─── Utility ─────────────────────────────────────────────────────────────────

    private static void pause() {
        System.out.println("\nPress Enter to continue...");
        scanner.nextLine();
    }
}
