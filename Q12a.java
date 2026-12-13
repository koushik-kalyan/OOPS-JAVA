import java.util.LinkedList;
import java.util.Scanner;

class BusRoute {
    private final LinkedList<String> stops = new LinkedList<>();

    void addAtBeginning(String stop) {
        stops.addFirst(stop);
        System.out.println("Bus stop '" + stop + "' added at the beginning of the route.");
    }

    void addAtEnd(String stop) {
        stops.addLast(stop);
        System.out.println("Bus stop '" + stop + "' added at the end of the route.");
    }

    void addAtPosition(int position, String stop) {
        if (position < 1 || position > stops.size() + 1) {
            System.out.println("Invalid position. Valid range is 1 to " + (stops.size() + 1) + ".");
            return;
        }
        stops.add(position - 1, stop);
        System.out.println("Bus stop '" + stop + "' added at position " + position + ".");
    }

    void removeByName(String stop) {
        if (stops.remove(stop)) {
            System.out.println("Bus stop '" + stop + "' removed from the route.");
        } else {
            System.out.println("Bus stop '" + stop + "' not found in the route.");
        }
    }

    void removeByPosition(int position) {
        if (position < 1 || position > stops.size()) {
            System.out.println("Invalid position. No bus stop exists at position " + position + ".");
            return;
        }
        String removed = stops.remove(position - 1);
        System.out.println("Bus stop '" + removed + "' at position " + position + " removed from the route.");
    }

    void search(String stop) {
        int index = stops.indexOf(stop);
        if (index >= 0) {
            System.out.println("Bus stop '" + stop + "' found at position " + (index + 1) + ".");
        } else {
            System.out.println("Bus stop '" + stop + "' not found in the route.");
        }
    }

    void display() {
        if (stops.isEmpty()) {
            System.out.println("The route has no bus stops.");
            return;
        }
        System.out.println("Bus Route:");
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < stops.size(); i++) {
            System.out.println((i + 1) + ". " + stops.get(i));
            sb.append(stops.get(i));
            if (i < stops.size() - 1) {
                sb.append(" -> ");
            }
        }
        System.out.println("Route: " + sb);
    }
}

public class Main {
    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = sc.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BusRoute route = new BusRoute();
        int choice;

        do {
            System.out.println("\n===== BUS ROUTE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add stop at beginning");
            System.out.println("2. Add stop at end");
            System.out.println("3. Add stop at a position");
            System.out.println("4. Remove stop by name");
            System.out.println("5. Remove stop by position");
            System.out.println("6. Search for a stop");
            System.out.println("7. Display route");
            System.out.println("8. Exit");
            choice = readInt(sc, "Enter your choice: ");

            switch (choice) {
                case 1:
                    System.out.print("Enter stop name: ");
                    route.addAtBeginning(sc.nextLine().trim());
                    break;
                case 2:
                    System.out.print("Enter stop name: ");
                    route.addAtEnd(sc.nextLine().trim());
                    break;
                case 3:
                    int pos = readInt(sc, "Enter position: ");
                    System.out.print("Enter stop name: ");
                    route.addAtPosition(pos, sc.nextLine().trim());
                    break;
                case 4:
                    System.out.print("Enter stop name to remove: ");
                    route.removeByName(sc.nextLine().trim());
                    break;
                case 5:
                    route.removeByPosition(readInt(sc, "Enter position to remove: "));
                    break;
                case 6:
                    System.out.print("Enter stop name to search: ");
                    route.search(sc.nextLine().trim());
                    break;
                case 7:
                    route.display();
                    break;
                case 8:
                    System.out.println("Exiting the system.");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        } while (choice != 8);

        sc.close();

        System.out.println();
        System.out.println("Koushik kalyan N");
        System.out.println("1WN25CS112");
    }
}
