# Simple To-Do List Application (Java AWT & Swing)

A basic, beginner-friendly To-Do List desktop application built using Java **AWT** and **Swing**.

## Features

- **Add Task**: Enter a task in the text box and click **Add** (or press `Enter`).
- **Mark Done**: Select a task from the list and click **Mark Done** to prefix it with `[Done]`.
- **Delete Task**: Select a task and click **Delete** to remove it.
- **Validation**: Shows a `JOptionPane` message dialog if the input is empty or no task is selected.

## Java GUI Concepts Used

| Concept | Classes / Interfaces Used | Purpose |
| :--- | :--- | :--- |
| **Swing Components** | `JFrame`, `JPanel`, `JLabel`, `JTextField`, `JButton`, `JList`, `JScrollPane`, `DefaultListModel`, `JOptionPane` | Builds the main window, input bar, scrollable list, buttons, and alert popups. |
| **AWT Layout Managers** | `BorderLayout`, `FlowLayout` | Places the input bar at `NORTH`, task list at `CENTER`, and action buttons at `SOUTH`. |
| **AWT Styling** | `Font` | Sets the font style and size for the task list. |
| **Event Handling** | `ActionListener`, `ActionEvent` | Handles clicks on **Add**, **Mark Done**, **Delete**, and `Enter` key press in `JTextField`. |

## How to Compile and Run

1. Make sure **JDK (Java Development Kit)** is installed (`javac` and `java` available).
2. Open a terminal in the folder containing `TodoListApp.java`.
3. Compile and run:
   ```bash
   javac TodoListApp.java
   java TodoListApp
   ```

## Expected Output

Running `java TodoListApp` opens a `420 x 360` window titled **To-Do List Application**:

1. **Top (`NORTH`)**: `Task:` label, text input box, and **Add** button.
2. **Center (`CENTER`)**: Scrollable list of tasks (for example: `[Done] Complete Java assignment`, `Read Swing notes`).
3. **Bottom (`SOUTH`)**: **Mark Done** and **Delete** buttons.
