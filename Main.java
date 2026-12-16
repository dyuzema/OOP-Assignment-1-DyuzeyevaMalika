
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Create locker room
        LockerRoom room = new LockerRoom(6);

        // Add lockers
        room.addLocker(10);
        room.addLocker(20);
        room.addLocker(20);
        room.addLocker(30);
        room.addLocker(50);
        room.addLocker(80);

        System.out.println("Locker Room System");
        System.out.println("Commands: put, take, where, status, report, exit");

        // Read commands
        while (true) {

            System.out.print("> ");

            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                continue;
            }

            String[] words = line.split("\\s+");

            try {

                // PUT command
                if (words[0].equals("put")) {

                    if (words.length != 3) {
                        throw new IllegalArgumentException(
                            "Use: put name size"
                        );
                    }

                    String name = words[1];
                    int size = Integer.parseInt(words[2]);

                    Student student = new Student(name, size);

                    Locker locker = room.put(student);

                    System.out.println(name + " -> locker "
                            + locker.getNumber() + " ("
                            + locker.getSize() + " l)");

                }

                // TAKE command
                else if (words[0].equals("take")) {

                    if (words.length != 2) {
                        throw new IllegalArgumentException(
                            "Use: take name"
                        );
                    }

                    String name = words[1];

                    Locker locker = room.findLocker(name);

                    room.take(name);

                    System.out.println(name
                            + " took the bag from locker "
                            + locker.getNumber());

                }

                // WHERE command
                else if (words[0].equals("where")) {

                    if (words.length != 2) {
                        throw new IllegalArgumentException(
                            "Use: where name"
                        );
                    }

                    String name = words[1];

                    Locker locker = room.findLocker(name);

                    if (locker == null) {
                        throw new IllegalArgumentException(
                            name + " has no locker"
                        );
                    }

                    System.out.println(name + ": locker "
                            + locker.getNumber());
                }

                // STATUS command
                else if (words[0].equals("status")) {

                    printStatus(room);
                }

                // REPORT command
                else if (words[0].equals("report")) {

                    printReport(room);
                }

                // EXIT command
                else if (words[0].equals("exit")) {

                    System.out.println("Program finished.");
                    break;
                }

                else {
                    throw new IllegalArgumentException(
                        "Unknown command"
                    );
                }

            } catch (NumberFormatException e) {

                System.out.println("Error: size must be a number");

            } catch (IllegalArgumentException e) {

                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    // Print all lockers
    public static void printStatus(LockerRoom room) {

        Locker[] lockers = room.getLockers();

        for (int i = 0; i < room.getCount(); i++) {

            Locker locker = lockers[i];

            System.out.print("Locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l): ");

            if (locker.isFree()) {

                System.out.println("free");

            } else {

                Student student = locker.getOwner();

                System.out.println(student.getName()
                        + ", bag " + student.getBagSize() + " l");
            }
        }
    }

    // Print complete report
    public static void printReport(LockerRoom room) {

        Locker[] lockers = room.getLockers();

        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < room.getCount(); i++) {

            Locker locker = lockers[i];

            if (locker.isFree()) {

                System.out.println("Locker " + locker.getNumber()
                        + " (" + locker.getSize() + " l): free");

                freeVolume += locker.getSize();

            } else {

                Student student = locker.getOwner();

                System.out.println("Locker " + locker.getNumber()
                        + " (" + locker.getSize() + " l): "
                        + student.getName()
                        + ", bag " + student.getBagSize()
                        + " l, empty " + locker.getEmptySpace() + " l");

                occupiedCount++;

                occupiedVolume += locker.getSize();
                bagVolume += student.getBagSize();
                emptyVolume += locker.getEmptySpace();
            }
        }

        System.out.println("Occupied lockers: "
                + occupiedCount + " of " + room.getCount());

        System.out.println("Free volume: " + freeVolume + " l");

        System.out.println("Occupied volume: "
                + occupiedVolume + " l (bags "
                + bagVolume + " l, empty "
                + emptyVolume + " l)");
    }
}
