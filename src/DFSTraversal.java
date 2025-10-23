import java.util.ArrayList;
import java.util.List;

public class DFSTraversal implements TraversalStrategy {
    @Override
    public List<Person> traverse(Person startPerson) {
        List<Person> result = new ArrayList<>();
        dfs(startPerson, result, new ArrayList<>());
        return result;
    }

    private void dfs(Person person, List<Person> result, List<Person> visited) {
        if (visited.contains(person)) return;

        visited.add(person);
        result.add(person);

        for (Person child : person.getChildren()) {
            dfs(child, result, visited);
        }
    }
}