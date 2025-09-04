import java.util.*;      // List, ArrayList, Map, LinkedHashMap, Scanner
import java.time.*;      // LocalDateTime for createdAt timestamps

/**
 * ToDoListApp.java
 *
 * A tiny command-line to-do list application.
 * - Add items
 * - Delete items by id
 * - View items in insertion order
 *
 * Structure:
 *  - ToDoItem : a single to-do entry (id, text, timestamp, done flag)
 *  - ToDoList : holds items and exposes a small public API (add/delete/list)
 *  - ToDoListApp (main) : CLI loop that uses ToDoList
 */
class ToDoItem {
    /** Unique id within the list (1, 2, 3, ...) */
    final int id;

    /** The task description */
    final String text;

    /** Timestamp when the item was created */
    final LocalDateTime createdAt;

    /** Optional "done" marker (not used by CLI yet, but ready if you want to extend) */
    boolean done;

    /** Create a new item with the given id and text. */
    ToDoItem(int id, String text) {
        this.id = id;
        this.text = text;
        this.createdAt = LocalDateTime.now();
        this.done = false;
    }
}

/**
 * Holds and manages to-do items.
 * This class is the "public API" your CLI calls into.
 */
class ToDoList {
    /** Next id to assign to a new item */
    private int nextId = 1;

    /**
     * We use LinkedHashMap to preserve insertion order when listing.
     * Key   = item id
     * Value = ToDoItem
     */
    private final Map<Integer, ToDoItem> items = new LinkedHashMap<>();

    /**
     * Add a new item with the given text.
     * @param text non-empty description for the task
     * @return the created ToDoItem (including its assigned id)
     * @throws IllegalArgumentException if text is null/blank
     */
    public ToDoItem add(String text) {
        if (text == null || text.trim().isEmpty()) {
            throw new IllegalArgumentException("Item text cannot be empty");
        }
        ToDoItem item = new ToDoItem(nextId, text.trim());
        items.put(nextId, item);
        nextId++; // prepare the next unique id
        return item; // <-- return the item (was null in your draft)
    }

    /**
     * Delete by id.
     * @param id the item id to remove
     * @return true if an item existed and was removed; false otherwise
     */
    public boolean delete(int id) {
        return items.remove(id) != null;
    }

    /**
     * Return items in insertion order.
     * We return a copy to prevent callers from mutating our internal map.
     */
    public List<ToDoItem> list() {
        return new ArrayList<>(items.values());
    }
}

/**
 * Minimal command-line interface for interacting with the ToDoList.
 */
public class ToDoListApp {
    public static void main(String[] args) {
        ToDoList todos = new ToDoList();
        Scanner sc = new Scanner(System.in);

        System.out.println("To-Do App");
        System.out.println("Commands: add <text> | del <id> | list | quit");

        while (true) {
            System.out.print("> ");
            String line = sc.nextLine().trim();

            if (line.equalsIgnoreCase("quit") || line.equalsIgnoreCase("exit")) {
                System.out.println("Bye!");
                break;

            } else if (line.startsWith("add ")) {
                String text = line.substring(4).trim();
                try {
                    ToDoItem it = todos.add(text);
                    System.out.println("Added  #" + it.id + "  " + it.text);
                } catch (IllegalArgumentException e) {
                    System.out.println("Cannot add empty item. Try: add buy milk");
                }

            } else if (line.startsWith("del ")) {
                try {
                    int id = Integer.parseInt(line.substring(4).trim());
                    boolean ok = todos.delete(id);
                    System.out.println(ok ? "Deleted #" + id : "No item with id " + id);
                } catch (NumberFormatException nfe) {
                    System.out.println("Please provide a valid numeric id. Example: del 2");
                }

            } else if (line.equalsIgnoreCase("list")) {
                List<ToDoItem> all = todos.list();
                if (all.isEmpty()) {
                    System.out.println("(no items)");
                } else {
                    // Pretty listing: ID aligned, show createdAt time (HH:mm) next to text
                    for (ToDoItem it : all) {
                        String time = it.createdAt.toLocalTime().withNano(0).toString(); // e.g., 14:05:12
                        System.out.printf("#%-3d %-8s %s%n", it.id, "[" + time + "]", it.text);
                    }
                }

            } else if (line.isEmpty()) {
                // ignore empty line
            } else {
                System.out.println("Unknown command. Try: add <text> | del <id> | list | quit");
            }
        }
    }
}
