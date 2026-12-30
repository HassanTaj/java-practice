/**
 * Practices text transformations, mutable builders and object reachability.
 */
public class StringsMemoryPractice {

    public static void run() {
        practiceStrings();
        practiceStringBuilder();
        practiceReferences();
    }

    /**
     * String values are immutable. Transformation methods return
     * another value instead of changing the original string.
     */
    private static void practiceStrings() {
        IO.println("\n=== STRING TRANSFORMATIONS ===");

        String original = "  Java Practice  ";
        String cleaned = original.trim();
        String upper = cleaned.toUpperCase(java.util.Locale.ROOT);
        String replaced = cleaned.replace("Practice", "Lab");

        IO.println("Original: [" + original + "]");
        IO.println("Trimmed: [" + cleaned + "]");
        IO.println("Uppercase: " + upper);
        IO.println("Replaced: " + replaced);
        IO.println("Original still unchanged: [" + original + "]");

        // equals() compares the text; == compares references.
        String copy = new String(cleaned);
        IO.println("Same text: " + cleaned.equals(copy));
        IO.println("Same object: " + (cleaned == copy));
    }

    /**
     * StringBuilder is mutable, making it useful when building
     * a string through repeated changes in a loop.
     */
    private static void practiceStringBuilder() {
        IO.println("\n=== STRING BUILDER ===");

        var builder = new StringBuilder("Practice topics: ");
        String[] topics = {"Strings", "Memory", "GC"};

        for (int i = 0; i < topics.length; i++) {
            if (i > 0) {
                builder.append(", ");
            }
            builder.append(topics[i]);
        }

        // toString() gives us an immutable String snapshot.
        String summary = builder.toString();
        builder.append(" and more");

        IO.println("Saved summary: " + summary);
        IO.println("Updated builder: " + builder);
    }

    /**
     * Local references can point to the same object. Removing one
     * reference does not make that object unreachable if another
     * live reference still points to it.
     */
    private static void practiceReferences() {
        IO.println("\n=== REFERENCES AND GARBAGE COLLECTION ===");

        var first = new PracticeNote("Review object reachability");
        var second = first;

        IO.println("Both references point to the same object: " + (first == second));
        first = null;
        IO.println("First reference: " + first);
        IO.println("Still reachable through second: " + second.text);

        // Once the last live path to the note is gone, it may be
        // eligible for collection. Collection timing is not guaranteed.
        second = null;
        IO.println("Both local references cleared; the note may be eligible for GC.");

        IO.println("Each thread has its own JVM stack of method frames.");
        IO.println("Objects are generally discussed as heap objects; the JVM may optimize allocation.");
        IO.println("GC reclaims eligible memory, but does not guarantee when collection happens.");
        IO.println("Reachable objects can still accumulate; close files and other resources explicitly.");
    }

    private static class PracticeNote {
        private final String text;

        private PracticeNote(String text) {
            this.text = text;
        }
    }
}
