
public class Locker {

    // Fields
    private int number;
    private int size;
    private Student owner;

    // Constructor
    public Locker(int number, int size) {

        if (number < 1) {
            throw new IllegalArgumentException("Invalid locker number");
        }

        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("A locker size must be 1-100");
        }

        this.number = number;
        this.size = size;
        this.owner = null;
    }

    // Check if locker is free
    public boolean isFree() {
        return owner == null;
    }

    // Put a student into the locker
    public void put(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }

        if (!isFree()) {
            throw new IllegalArgumentException("Locker is occupied");
        }

        if (student.getBagSize() > size) {
            throw new IllegalArgumentException("Bag is too big");
        }

        owner = student;
    }

    // Take the bag from the locker
    public Student take() {

        if (isFree()) {
            throw new IllegalArgumentException("Locker is already free");
        }

        Student student = owner;
        owner = null;

        return student;
    }

    // Calculate empty space
    public int getEmptySpace() {

        if (isFree()) {
            return size;
        }

        return size - owner.getBagSize();
    }

    // Getters
    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public Student getOwner() {
        return owner;
    }
}
