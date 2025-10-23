import java.util.List;

public interface FamilyComponent {
    String display();
    List<FamilyComponent> getChildren();
    Person getPerson();
}