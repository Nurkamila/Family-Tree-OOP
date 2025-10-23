import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class PersonNode implements FamilyComponent {
    private final Person person;
    private final List<FamilyComponent> children;

    public PersonNode(Person person) {
        this.person = person;
        this.children = new ArrayList<>();
    }

    public void addChild(FamilyComponent child) {
        children.add(child);
    }

    @Override
    public String display() {
        return person.toString();
    }

    @Override
    public List<FamilyComponent> getChildren() {
        return new ArrayList<>(children);
    }

    @Override
    public Person getPerson() {
        return person;
    }

    public List<Person> getAllDescendants() {
        List<Person> descendants = new ArrayList<>();
        for (FamilyComponent child : children) {
            descendants.add(child.getPerson());
            if (child instanceof PersonNode) {
                descendants.addAll(((PersonNode) child).getAllDescendants());
            }
        }
        return descendants;
    }
}