public class PersonFactory {
    private int idCounter = 1;

    public Person createPerson(String fullName, Gender gender, int birthYear, Integer deathYear) {
        String id = "P" + String.format("%03d", idCounter++);

        Person person;
        int currentYear = java.time.Year.now().getValue();
        int age = currentYear - birthYear;

        if (age < 18) {
            person = new Minor(id, fullName, gender, birthYear, deathYear);
        } else {
            person = new Adult(id, fullName, gender, birthYear, deathYear);
        }

        return person;
    }

    public void resetIdCounter() {
        idCounter = 1;
    }
}