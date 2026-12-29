import java.util.Objects;

/**
 * Identifies an employee using an immutable ID.
 *
 * HashMap relies on both equals() and hashCode() when storing
 * and finding keys. The ID cannot change after construction,
 * so the key remains safe to use while it is in the map.
 */
public final class EmployeeKey {
    private final String employeeId;

    public EmployeeKey(String employeeId) {
        this.employeeId = Objects.requireNonNull(employeeId, "employeeId");
    }

    public String employeeId() {
        return employeeId;
    }

    /**
     * Two keys represent the same employee when their IDs match.
     * Other employee details do not affect the key's identity.
     */
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof EmployeeKey)) return false;
        EmployeeKey that = (EmployeeKey) other;
        return employeeId.equals(that.employeeId);
    }

    /**
     * Equal keys must return the same hash code.
     * Different IDs can still produce the same hash code.
     */
    @Override
    public int hashCode() {
        return employeeId.hashCode();
    }

    @Override
    public String toString() {
        return employeeId;
    }
}
