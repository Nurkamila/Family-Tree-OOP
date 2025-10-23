import java.util.Objects;

public class Marriage {
    private final Person person1;
    private final Person person2;
    private final int marriageYear;
    private Integer divorceYear;

    public Marriage(Person person1, Person person2, int marriageYear) {
        this.person1 = Objects.requireNonNull(person1);
        this.person2 = Objects.requireNonNull(person2);
        this.marriageYear = marriageYear;
    }

    public void divorce(int year) {
        if (year <= marriageYear) {
            throw new IllegalArgumentException("Divorce year must be after marriage year");
        }
        this.divorceYear = year;
    }

    public boolean isActive() {
        return divorceYear == null;
    }

    public Person getSpouse(Person person) {
        if (person.equals(person1)) return person2;
        if (person.equals(person2)) return person1;
        throw new IllegalArgumentException("Person not in this marriage");
    }

    // Getters
    public Person getPerson1() { return person1; }
    public Person getPerson2() { return person2; }
    public int getMarriageYear() { return marriageYear; }
    public Integer getDivorceYear() { return divorceYear; }
}