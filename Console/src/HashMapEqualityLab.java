import java.util.HashMap;

/**
 * Practices collisions, equality, resizing and mutable keys.
 */
public class HashMapEqualityLab {

    public static void run() {
        practiceCollisionsAndEquality();
        practiceResize();
        practiceMutableKey();
    }

    /**
     * A collision occurs when different keys have the same hash.
     * HashMap uses equals() to distinguish them.
     */
    private static void practiceCollisionsAndEquality() {
        IO.println("\n=== COLLISIONS AND EQUALITY ===");

        // These strings have the same hash code but are not equal.
        var first = new EmployeeKey("Aa");
        var second = new EmployeeKey("BB");
        var equalCopy = new EmployeeKey("Aa");
        var employees = new HashMap<EmployeeKey, String>();

        employees.put(first, "Ayesha");
        employees.put(second, "Bilal");

        IO.println("Same hash: " + (first.hashCode() == second.hashCode()));
        IO.println("Keys are equal: " + first.equals(second));
        IO.println("First employee: " + employees.get(first));
        IO.println("Second employee: " + employees.get(second));

        // An equal key has the same hash code and finds the value
        // even though it is a different object.
        IO.println("Equal keys: " + first.equals(equalCopy));
        IO.println("Equal keys have equal hashes: "
                + (first.hashCode() == equalCopy.hashCode()));
        IO.println("Lookup using equal key: " + employees.get(equalCopy));

        // Putting an equal key replaces the value, not the entry.
        employees.put(equalCopy, "Ayesha updated");
        IO.println("Updated employee: " + employees.get(first));
        IO.println("Number of employees: " + employees.size());
    }

    /**
     * As a HashMap grows, its table can resize. Entries remain
     * available after they are redistributed into the larger table.
     */
    private static void practiceResize() {
        IO.println("\n=== HASH MAP GROWTH ===");

        var employees = new HashMap<EmployeeKey, String>();

        // Adding 100 entries exercises growth in the usual
        // default HashMap implementation.
        for (int i = 0; i < 100; i++) {
            employees.put(new EmployeeKey("EMP-" + i), "Employee " + i);
        }

        IO.println("Number of employees: " + employees.size());
        IO.println("Lookup after growth: " + employees.get(new EmployeeKey("EMP-50")));
    }

    /**
     * Changing a key's hash after insertion can make its entry
     * impossible to find using a normal lookup.
     */
    private static void practiceMutableKey() {
        IO.println("\n=== MUTABLE KEY RISK ===");

        var employees = new HashMap<MutableKey, String>();
        var key = new MutableKey(1);
        employees.put(key, "Hassan");

        IO.println("Before changing the ID: " + employees.get(key));

        // The entry was stored using the old hash code.
        key.id = 2;

        IO.println("After changing the ID: " + employees.get(key));
        IO.println("Entry still in map: " + (employees.size() == 1));
    }

    /**
     * Intentionally mutable for the example above. EmployeeKey
     * avoids this problem by keeping its ID immutable.
     */
    private static class MutableKey {
        private int id;

        private MutableKey(int id) {
            this.id = id;
        }

        @Override
        public boolean equals(Object obj) {
            return obj instanceof MutableKey key && id == key.id;
        }

        @Override
        public int hashCode() {
            return Integer.hashCode(id);
        }
    }
}
