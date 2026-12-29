
import java.util.*;

public class CollectionsPractice {

    /**
     * Runs all collection examples independently.
     * Each example starts with the same employee dataset.
     */
    public static void run() {
        practiceArrayList();
        practiceLinkedList();
        practiceHashSet();
        practiceTreeSet();
        practiceHashMap();
        compareCollections();
    }

    /**
     * Immutable employee model.
     *
     * Records automatically generate constructors, accessors,
     * equals(), hashCode() and toString().
     *
     * We override equality because an employee's identity
     * should depend on their ID, not their other properties.
     */
    private record Employee(
            int id,
            String name,
            String department,
            double salary
    ) {
        @Override
        public boolean equals(Object obj) {
            return obj instanceof Employee employee
                    && id == employee.id();
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }
    }

    /**
     * Returns sample employees with intentionally unordered IDs
     * so we can observe how different collections handle ordering.
     */
    private static List<Employee> getEmployees() {
        return List.of(
                new Employee(103, "Ali", "Engineering", 150000),
                new Employee(101, "Hassan", "Engineering", 200000),
                new Employee(105, "Ahmed", "HR", 90000),
                new Employee(102, "Sara", "Finance", 120000),
                new Employee(104, "Usman", "Engineering", 180000)
        );
    }

    /**
     * ArrayList uses a dynamically resizable array.
     *
     * Prefer it when frequent index-based access and iteration
     * are required. Inserting or removing from the middle
     * requires shifting subsequent elements.
     */
    private static void practiceArrayList() {

        printHeader("ARRAY LIST");

        var employees = new ArrayList<>(getEmployees());

        IO.println("Initial employees:");
        printEmployees(employees);

        // Append an employee: amortized O(1).
        employees.add(new Employee(106, "Hamza", "IT", 110000));

        // Direct access by index: O(1).
        IO.println("\nEmployee at index 2:");
        IO.println(employees.get(2));

        // Searching by ID requires scanning the list: O(n).
        IO.println("\nEmployee with ID 101:");
        IO.println(findEmployee(employees, 101));

        // Records are immutable, so updating means replacing
        // the existing record. Index-based replacement: O(1).
        employees.set(
                1,
                new Employee(101, "Hassan", "Engineering", 250000)
        );

        IO.println("\nUpdated employee:");
        IO.println(employees.get(1));

        // Lists allow duplicate elements.
        employees.add(employees.getFirst());

        IO.println("\nAfter adding a duplicate:");
        printEmployees(employees);

        // Removing from the middle shifts elements: O(n).
        employees.remove(2);

        IO.println("\nAfter removing index 2:");
        printEmployees(employees);

        IO.println("""
                
                Characteristics:
                - Allows duplicates
                - Maintains insertion order
                - Fast random access
                - Uses a backing array with spare capacity
                """);
    }

    /**
     * LinkedList uses a doubly linked list.
     *
     * Every node contains an element and references to its
     * previous and next nodes.
     *
     * Operations at either end are efficient, but random
     * access requires traversing the list.
     */
    private static void practiceLinkedList() {

        printHeader("LINKED LIST");

        var employees = new LinkedList<>(getEmployees());

        // Insert at either end without shifting elements: O(1).
        employees.addFirst(
                new Employee(106, "Hamza", "IT", 110000)
        );

        employees.addLast(
                new Employee(107, "Bilal", "Marketing", 100000)
        );

        IO.println("After adding first and last:");
        printEmployees(employees);

        // Accessing either end is O(1).
        IO.println("\nFirst employee:");
        IO.println(employees.getFirst());

        IO.println("\nLast employee:");
        IO.println(employees.getLast());

        // Accessing an arbitrary index requires traversal: O(n).
        IO.println("\nEmployee at index 3:");
        IO.println(employees.get(3));

        // Searching by employee ID: O(n).
        IO.println("\nEmployee with ID 101:");
        IO.println(findEmployee(employees, 101));

        // Replacing an element by index also requires traversal.
        employees.set(
                3,
                new Employee(105, "Ahmed", "HR", 110000)
        );

        // Like ArrayList, LinkedList allows duplicates.
        employees.add(employees.getFirst());

        IO.println("\nAfter adding a duplicate:");
        printEmployees(employees);

        // Removing elements from either end: O(1).
        employees.removeFirst();
        employees.removeLast();

        IO.println("\nAfter removing first and last:");
        printEmployees(employees);

        IO.println("""
                
                Characteristics:
                - Allows duplicates
                - Maintains insertion order
                - Slow random access
                - Additional memory overhead for nodes and references
                """);
    }

    /**
     * HashSet stores unique elements without guaranteeing order.
     *
     * It uses hashCode() and equals() to identify duplicates.
     * Internally, HashSet is backed by a HashMap.
     */
    private static void practiceHashSet() {

        printHeader("HASH SET");

        var employees = new HashSet<>(getEmployees());

        IO.println("Initial employees:");
        printEmployees(employees);

        // Adding a unique employee: average O(1).
        boolean added = employees.add(
                new Employee(106, "Hamza", "IT", 110000)
        );

        IO.println("\nNew employee added: " + added);

        // Same ID means the employee already exists,
        // regardless of their other properties.
        boolean duplicateAdded = employees.add(
                new Employee(101, "Duplicate Hassan", "IT", 50000)
        );

        IO.println("Duplicate employee added: " + duplicateAdded);

        var searchEmployee = new Employee(101, "", "", 0);

        // Membership checks: average O(1).
        IO.println("\nEmployee 101 exists: "
                + employees.contains(searchEmployee));

        // Sets do not support replacing elements by index.
        // Remove the original record and add its replacement.
        employees.remove(searchEmployee);

        employees.add(
                new Employee(101, "Hassan", "Engineering", 250000)
        );

        IO.println("\nAfter updating employee 101:");
        printEmployees(employees);

        // Removing an employee: average O(1).
        employees.remove(new Employee(103, "", "", 0));

        IO.println("\nAfter removing employee 103:");
        printEmployees(employees);

        IO.println("""
                
                Characteristics:
                - Does not allow duplicates
                - Does not guarantee ordering
                - Fast membership checks
                - Uses hash table buckets and entries
                """);
    }

    /**
     * TreeSet maintains unique elements in sorted order.
     *
     * Internally, it uses a red-black tree through TreeMap.
     * Its comparator determines both ordering and uniqueness.
     */
    private static void practiceTreeSet() {

        printHeader("TREE SET");

        // Employees are sorted and compared using their IDs.
        var employees = new TreeSet<>(
                Comparator.comparingInt(Employee::id)
        );

        employees.addAll(getEmployees());

        IO.println("Employees sorted by ID:");
        printEmployees(employees);

        // Inserting an employee: O(log n).
        employees.add(
                new Employee(106, "Hamza", "IT", 110000)
        );

        // The comparator returns zero for matching IDs.
        boolean duplicateAdded = employees.add(
                new Employee(101, "Duplicate Hassan", "IT", 50000)
        );

        IO.println("\nDuplicate added: " + duplicateAdded);

        // Searching through the balanced tree: O(log n).
        IO.println("Employee 104 exists: " +
                employees.contains(new Employee(104, "", "", 0)));

        // Replace an existing immutable employee record.
        employees.remove(new Employee(101, "", "", 0));

        employees.add(
                new Employee(101, "Hassan", "Engineering", 250000)
        );

        // Retrieve the smallest and largest elements.
        IO.println("\nLowest employee ID:");
        IO.println(employees.first());

        IO.println("\nHighest employee ID:");
        IO.println(employees.last());

        var reference = new Employee(103, "", "", 0);

        // Demonstrate TreeSet's navigation methods.
        IO.println("\nClosest employee below ID 103:");
        IO.println(employees.lower(reference));

        IO.println("\nClosest employee above ID 103:");
        IO.println(employees.higher(reference));

        // Floor includes the reference element if it exists.
        IO.println("\nFloor of ID 103:");
        IO.println(employees.floor(reference));

        // Ceiling also includes the reference element.
        IO.println("\nCeiling of ID 103:");
        IO.println(employees.ceiling(reference));

        // Retrieve employees within an inclusive ID range.
        IO.println("\nEmployees between IDs 102 and 105:");

        printEmployees(employees.subSet(
                new Employee(102, "", "", 0),
                true,
                new Employee(105, "", "", 0),
                true
        ));

        // Removing an employee: O(log n).
        employees.remove(reference);

        IO.println("\nAfter removing employee 103:");
        printEmployees(employees);

        IO.println("""
                
                Characteristics:
                - Does not allow duplicates
                - Automatically maintains sorted order
                - Supports range queries
                - Uses tree nodes and balancing metadata
                """);
    }

    /**
     * HashMap stores data as key-value pairs.
     *
     * The employee ID acts as the key, allowing us to retrieve
     * an employee without scanning the entire repository.
     */
    private static void practiceHashMap() {

        printHeader("HASH MAP");

        var employees = new HashMap<Integer, Employee>();

        // Populate the repository using employee IDs as keys.
        getEmployees().forEach(employee ->
                employees.put(employee.id(), employee)
        );

        // Insert a new employee: average O(1).
        employees.put(
                106,
                new Employee(106, "Hamza", "IT", 110000)
        );

        // Retrieve an employee directly by ID: average O(1).
        IO.println("Employee with ID 101:");
        IO.println(employees.get(101));

        // Check whether a particular key exists.
        IO.println("\nEmployee 105 exists: "
                + employees.containsKey(105));

        // Putting a value against an existing key replaces it.
        employees.put(
                101,
                new Employee(101, "Hassan", "Engineering", 300000)
        );

        IO.println("\nUpdated employee:");
        IO.println(employees.get(101));

        // Prevent accidentally overwriting an existing employee.
        employees.putIfAbsent(
                101,
                new Employee(101, "Duplicate Hassan", "IT", 50000)
        );

        IO.println("\nAfter putIfAbsent:");
        IO.println(employees.get(101));

        // Update an employee only when the key has a non-null value.
        employees.computeIfPresent(
                102,
                (id, employee) -> new Employee(
                        id,
                        employee.name(),
                        employee.department(),
                        employee.salary() + 20000
                )
        );

        IO.println("\nEmployee 102 after salary increment:");
        IO.println(employees.get(102));

        // Return a fallback when the requested key does not exist.
        IO.println("\nSearching for missing employee:");

        IO.println(employees.getOrDefault(
                999,
                new Employee(0, "Not Found", "", 0)
        ));

        // Remove an employee by ID: average O(1).
        employees.remove(103);

        IO.println("\nAll employee records:");

        employees.forEach((id, employee) ->
                IO.println(id + " => " + employee)
        );

        // Retrieve keys and values independently.
        IO.println("\nAll employee IDs:");
        IO.println(employees.keySet());

        IO.println("\nAll employee values:");
        printEmployees(employees.values());

        // Searching by a non-key property requires scanning
        // the map's values instead of using a direct lookup.
        IO.println("\nEngineering department employees:");

        employees.values()
                .stream()
                .filter(employee ->
                        employee.department().equals("Engineering"))
                .forEach(IO::println);

        IO.println("""
                
                Characteristics:
                - Does not allow duplicate keys
                - Allows duplicate values
                - Does not guarantee ordering
                - Fast key-based lookup
                - Uses hash table buckets and entries
                """);
    }

    /**
     * Compares theoretical time complexities and memory overhead.
     * These are Big-O estimates, not measured execution times.
     */
    private static void compareCollections() {

        printHeader("COLLECTION COMPLEXITY COMPARISON");

        printComplexity(
                "Collection", "Insert", "Search", "Delete", "Index Access"
        );

        IO.println("-".repeat(75));

        printComplexity(
                "ArrayList", "O(1)*", "O(n)", "O(n)", "O(1)"
        );

        printComplexity(
                "LinkedList", "O(1)**", "O(n)", "O(n)", "O(n)"
        );

        printComplexity(
                "HashSet", "O(1) avg", "O(1) avg", "O(1) avg", "N/A"
        );

        printComplexity(
                "TreeSet", "O(log n)", "O(log n)", "O(log n)", "N/A"
        );

        printComplexity(
                "HashMap", "O(1) avg", "O(1) avg", "O(1) avg", "N/A"
        );

        IO.println("""
                
                Notes:
                * ArrayList append is amortized O(1).
                ** LinkedList insertion at either end is O(1).
                Delete refers to deletion by value or key.
                HashMap search refers to lookup by key.
                HashSet and TreeSet search refers to membership checks.
                """);

        printHeader("MEMORY TRADE-OFFS");

        IO.println("""
                ArrayList  : Backing array and unused capacity.
                LinkedList : Node objects and two link references.
                HashSet    : Hash table buckets and entry objects.
                TreeSet    : Tree nodes and balancing metadata.
                HashMap    : Hash table buckets, keys and values.
                """);

        printHeader("RECOMMENDED USE CASES");

        IO.println("""
                ArrayList  : Indexed access and ordered records.
                LinkedList : Frequent operations at either end.
                HashSet    : Unique records and membership checks.
                TreeSet    : Sorted unique records and range queries.
                HashMap    : Employee repository with ID-based lookup.
                """);
    }

    /**
     * Performs a linear search for an employee.
     *
     * Accepting Collection allows us to reuse this method
     * with different collection implementations.
     */
    private static Employee findEmployee(
            Collection<Employee> employees,
            int id
    ) {
        return employees.stream()
                .filter(employee -> employee.id() == id)
                .findFirst()
                .orElse(null);
    }

    /**
     * Prints every employee using the record's generated toString().
     */
    private static void printEmployees(
            Collection<Employee> employees
    ) {
        employees.forEach(IO::println);
    }

    /**
     * Separates examples visually in the console.
     */
    private static void printHeader(String title) {
        IO.println("\n" + "=".repeat(75));
        IO.println(title);
        IO.println("=".repeat(75));
    }

    /**
     * Prints a formatted row in the complexity comparison table.
     *
     * IO does not provide printf(), so we format the string
     * before passing it to IO.print().
     */
    private static void printComplexity(
            String collection,
            String insert,
            String search,
            String delete,
            String access
    ) {
        IO.print("%-15s %-15s %-15s %-15s %-15s%n".formatted(
                collection,
                insert,
                search,
                delete,
                access
        ));
    }
}
