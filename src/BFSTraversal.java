import java.util.*;

public class BFSTraversal implements TraversalStrategy {
    @Override
    public List<Person> traverse(Person startPerson) {
        List<Person> result = new ArrayList<>();
        Queue<Person> queue = new LinkedList<>();
        Set<Person> visited = new HashSet<>();

        queue.offer(startPerson);
        visited.add(startPerson);

        while (!queue.isEmpty()) {
            Person current = queue.poll();
            result.add(current);

            for (Person child : current.getChildren()) {
                if (!visited.contains(child)) {
                    visited.add(child);
                    queue.offer(child);
                }
            }
        }

        return result;
    }
}