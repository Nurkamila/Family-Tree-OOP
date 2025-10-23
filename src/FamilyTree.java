import java.util.*;
import java.util.stream.Collectors;

public class FamilyTree {
    private final Map<String, Person> people;
    private final PersonFactory personFactory;
    private TraversalStrategy traversalStrategy;

    public FamilyTree() {
        this.people = new HashMap<>();
        this.personFactory = new PersonFactory();
        this.traversalStrategy = new DFSTraversal(); // Default strategy
    }

    public void setTraversalStrategy(TraversalStrategy strategy) {
        this.traversalStrategy = strategy;
    }

    public Person addPerson(String fullName, Gender gender, int birthYear, Integer deathYear) {
        Person person = personFactory.createPerson(fullName, gender, birthYear, deathYear);
        people.put(person.getId(), person);
        return person;
    }

    public void addParentChildRelationship(String parentId, String childId) {
        Person parent = getPerson(parentId);
        Person child = getPerson(childId);
        parent.addChild(child);
    }

    public void marry(String person1Id, String person2Id, int year) {
        Person person1 = getPerson(person1Id);
        Person person2 = getPerson(person2Id);
        person1.marry(person2, year);
    }

    public void divorce(String personId, int year) {
        Person person = getPerson(personId);
        person.divorce(year);
    }

    public List<Person> getAncestors(String personId, int generations) {
        Person person = getPerson(personId);
        return getAncestors(person, generations, 0);
    }

    private List<Person> getAncestors(Person person, int maxGenerations, int currentGeneration) {
        List<Person> ancestors = new ArrayList<>();
        if (currentGeneration >= maxGenerations) return ancestors;

        for (Person parent : person.getParents()) {
            ancestors.add(parent);
            ancestors.addAll(getAncestors(parent, maxGenerations, currentGeneration + 1));
        }
        return ancestors;
    }

    public List<Person> getDescendants(String personId, int generations) {
        Person person = getPerson(personId);
        return traversalStrategy.traverse(person).stream()
                .skip(1) // Skip the starting person
                .limit(generations * 10) // Rough limit
                .collect(Collectors.toList());
    }

    public List<Person> getSiblings(String personId) {
        Person person = getPerson(personId);
        Set<Person> siblings = new HashSet<>();

        for (Person parent : person.getParents()) {
            siblings.addAll(parent.getChildren());
        }
        siblings.remove(person); // Remove self

        return new ArrayList<>(siblings);
    }

    public List<Person> getChildren(String personId) {
        Person person = getPerson(personId);
        return new ArrayList<>(person.getChildren());
    }

    public Optional<Person> getSpouse(String personId) {
        Person person = getPerson(personId);
        return person.getMarriage()
                .filter(Marriage::isActive)
                .map(marriage -> marriage.getSpouse(person));
    }

    public Person getPerson(String id) {
        Person person = people.get(id);
        if (person == null) {
            throw new IllegalArgumentException("Person with ID " + id + " not found");
        }
        return person;
    }

    public Collection<Person> getAllPeople() {
        return Collections.unmodifiableCollection(people.values());
    }

    public PersonNode buildFamilyTree(String rootPersonId) {
        Person rootPerson = getPerson(rootPersonId);
        return buildNode(rootPerson, new HashSet<>());
    }

    private PersonNode buildNode(Person person, Set<Person> visited) {
        if (visited.contains(person)) {
            return null; // Cycle detected
        }
        visited.add(person);

        PersonNode node = new PersonNode(person);
        for (Person child : person.getChildren()) {
            PersonNode childNode = buildNode(child, visited);
            if (childNode != null) {
                node.addChild(childNode);
            }
        }
        return node;
    }
}