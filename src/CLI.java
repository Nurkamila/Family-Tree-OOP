import java.util.*;

public class CLI {
    private final FamilyTree familyTree;
    private final Scanner scanner;

    public CLI(FamilyTree familyTree) {
        this.familyTree = familyTree;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println("=== Family Tree OOP Application ===");
        System.out.println("Available commands:");
        System.out.println("ADD_PERSON \"<Full Name>\" <Gender> <BirthYear> [DeathYear]");
        System.out.println("ADD_PARENT_CHILD <parentId> <childId>");
        System.out.println("MARRY <personAId> <personBId> <Year>");
        System.out.println("ANCESTORS <personId> <generations>");
        System.out.println("DESCENDANTS <personId> <generations>");
        System.out.println("SIBLINGS <personId>");
        System.out.println("SHOW <personId>");
        System.out.println("SET_TRAVERSAL <DFS|BFS>");
        System.out.println("EXIT");
        System.out.println();

        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.equalsIgnoreCase("EXIT")) {
                break;
            }

            try {
                processCommand(input);
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private void processCommand(String input) {
        String[] parts = input.split("\\s+", 2);
        String command = parts[0].toUpperCase();
        String arguments = parts.length > 1 ? parts[1] : "";

        switch (command) {
            case "ADD_PERSON":
                handleAddPerson(arguments);
                break;
            case "ADD_PARENT_CHILD":
                handleAddParentChild(arguments);
                break;
            case "MARRY":
                handleMarry(arguments);
                break;
            case "ANCESTORS":
                handleAncestors(arguments);
                break;
            case "DESCENDANTS":
                handleDescendants(arguments);
                break;
            case "SIBLINGS":
                handleSiblings(arguments);
                break;
            case "SHOW":
                handleShow(arguments);
                break;
            case "SET_TRAVERSAL":
                handleSetTraversal(arguments);
                break;
            default:
                System.out.println("Unknown command: " + command);
        }
    }

    private void handleAddPerson(String arguments) {
        String[] parts = parseQuotedString(arguments);
        if (parts.length < 3) {
            throw new IllegalArgumentException("Invalid arguments for ADD_PERSON");
        }

        String fullName = parts[0];
        Gender gender = Gender.valueOf(parts[1].toUpperCase());
        int birthYear = Integer.parseInt(parts[2]);
        Integer deathYear = parts.length > 3 ? Integer.parseInt(parts[3]) : null;

        Person person = familyTree.addPerson(fullName, gender, birthYear, deathYear);
        System.out.println("-> " + person.getId());
    }

    private void handleAddParentChild(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Need exactly 2 IDs");
        }
        familyTree.addParentChildRelationship(parts[0], parts[1]);
        System.out.println("OK");
    }

    private void handleMarry(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Need exactly 2 IDs and a year");
        }
        familyTree.marry(parts[0], parts[1], Integer.parseInt(parts[2]));
        System.out.println("OK");
    }

    private void handleAncestors(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Need person ID and generations");
        }
        List<Person> ancestors = familyTree.getAncestors(parts[0], Integer.parseInt(parts[1]));
        printPersonList("Ancestors", ancestors);
    }

    private void handleDescendants(String arguments) {
        String[] parts = arguments.split("\\s+");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Need person ID and generations");
        }
        List<Person> descendants = familyTree.getDescendants(parts[0], Integer.parseInt(parts[1]));
        printPersonList("Descendants", descendants);
    }

    private void handleSiblings(String arguments) {
        List<Person> siblings = familyTree.getSiblings(arguments.trim());
        printPersonList("Siblings", siblings);
    }

    private void handleShow(String arguments) {
        Person person = familyTree.getPerson(arguments.trim());
        Optional<Person> spouse = familyTree.getSpouse(person.getId());
        List<Person> children = familyTree.getChildren(person.getId());

        System.out.printf("%s | %s | %s | b.%d | %s | spouse=%s | children=%d | %s%n",
                person.getId(), person.getFullName(), person.getGender(),
                person.getBirthYear(), person.isAlive() ? "alive" : "deceased",
                spouse.map(Person::getId).orElse("none"),
                children.size(),
                person.getLifeStage());
    }

    private void handleSetTraversal(String arguments) {
        switch (arguments.trim().toUpperCase()) {
            case "DFS":
                familyTree.setTraversalStrategy(new DFSTraversal());
                System.out.println("Traversal strategy set to DFS");
                break;
            case "BFS":
                familyTree.setTraversalStrategy(new BFSTraversal());
                System.out.println("Traversal strategy set to BFS");
                break;
            default:
                throw new IllegalArgumentException("Unknown traversal strategy. Use DFS or BFS");
        }
    }

    private String[] parseQuotedString(String input) {
        List<String> parts = new ArrayList<>();
        boolean inQuotes = false;
        StringBuilder current = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (c == '"') {
                inQuotes = !inQuotes;
            } else if (c == ' ' && !inQuotes) {
                if (current.length() > 0) {
                    parts.add(current.toString());
                    current.setLength(0);
                }
            } else {
                current.append(c);
            }
        }

        if (current.length() > 0) {
            parts.add(current.toString());
        }

        return parts.toArray(new String[0]);
    }

    private void printPersonList(String title, List<Person> people) {
        if (people.isEmpty()) {
            System.out.println("<none>");
            return;
        }

        System.out.println(title + ":");
        for (int i = 0; i < people.size(); i++) {
            System.out.printf("  %d. %s%n", i + 1, people.get(i));
        }
    }
}