
public class LockerRoom {

    // Fields
    private Locker[] lockers;
    private int count;

    // Constructor
    public LockerRoom(int capacity) {

        if (capacity < 1) {
            throw new IllegalArgumentException("Invalid capacity");
        }

        lockers = new Locker[capacity];
        count = 0;
    }

    // Add a new locker
    public void addLocker(int size) {

        if (count >= lockers.length) {
            throw new IllegalArgumentException("No space for new locker");
        }

        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    // Put a student into the best locker
    public Locker put(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        // Check if student already has a locker
        for (int i = 0; i < count; i++) {

            if (!lockers[i].isFree() &&
                lockers[i].getOwner().getName().equals(student.getName())) {

                throw new IllegalArgumentException(
                    student.getName() + " already has a locker"
                );
            }
        }

        // Find the smallest suitable free locker
        Locker bestLocker = null;

        for (int i = 0; i < count; i++) {

            Locker current = lockers[i];

            if (current.isFree() &&
                current.getSize() >= student.getBagSize()) {

                if (bestLocker == null ||
                    current.getSize() < bestLocker.getSize() ||
                    (current.getSize() == bestLocker.getSize() &&
                     current.getNumber() < bestLocker.getNumber())) {

                    bestLocker = current;
                }
            }
        }

        // Check if a suitable locker was found
        if (bestLocker == null) {
            throw new IllegalArgumentException(
                "No free locker for " + student.getName()
            );
        }

        bestLocker.put(student);

        return bestLocker;
    }

    // Take a student's bag
    public Student take(String name) {

        for (int i = 0; i < count; i++) {

            if (!lockers[i].isFree() &&
                lockers[i].getOwner().getName().equals(name)) {

                return lockers[i].take();
            }
        }

        throw new IllegalArgumentException(name + " has no locker");
    }

    // Find a student's locker
    public Locker findLocker(String name) {

        for (int i = 0; i < count; i++) {

            if (!lockers[i].isFree() &&
                lockers[i].getOwner().getName().equals(name)) {

                return lockers[i];
            }
        }

        return null;
    }

    // Getters
    public int getCount() {
        return count;
    }

    public Locker[] getLockers() {
        return lockers;
    }
}