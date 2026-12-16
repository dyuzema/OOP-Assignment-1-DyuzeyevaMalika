
public class Student {

    // храним имя студента и сумки
    private String name;
    private int bagSize;

    // Constructor создаёт студента
    public Student(String name, int bagSize) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Student name cannot be empty");
        }

        if (bagSize < 1 || bagSize > 100) {
            throw new IllegalArgumentException("A bag must have 1-100 l");
        }
    //сохраняем имя
        this.name = name;
        this.bagSize = bagSize;
    }

    // Getter for name
    public String getName() {
        return name;
    }

    // Getter for bagSize
    public int getBagSize() {
        return bagSize;
    }

    // Setter for bagSize
    public void setBagSize(int size) {
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("A bag must have 1-100 l");
        }

        this.bagSize = size;
    }
}

