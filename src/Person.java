import java.util.*;

public abstract class Person {
    private final String id;
    private String fullName;
    private final Gender gender;
    private final int birthYear;
    private Integer deathYear;
    private final List<Person> parents;
    private final List<Person> children;
    private Marriage marriage;

    public Person(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        validateInputs(id, fullName, birthYear, deathYear);

        this.id = id;
        this.fullName = fullName;
        this.gender = gender;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
        this.parents = new ArrayList<>();
        this.children = new ArrayList<>();
    }

    private void validateInputs(String id, String fullName, int birthYear, Integer deathYear) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("ID cannot be null or empty");
        }
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be null or empty");
        }
        if (birthYear > java.time.Year.now().getValue()) {
            throw new IllegalArgumentException("Birth year cannot be in the future");
        }
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
    }

    // Abstract methods for polymorphism
    public abstract boolean canMarry();
    public abstract String getLifeStage();

    // Getters
    public String getId() { return id; }
    public String getFullName() { return fullName; }
    public Gender getGender() { return gender; }
    public int getBirthYear() { return birthYear; }
    public Integer getDeathYear() { return deathYear; }
    public List<Person> getParents() { return Collections.unmodifiableList(parents); }
    public List<Person> getChildren() { return Collections.unmodifiableList(children); }
    public Optional<Marriage> getMarriage() { return Optional.ofNullable(marriage); }

    // Setters with validation
    public void setFullName(String fullName) {
        if (fullName == null || fullName.trim().isEmpty()) {
            throw new IllegalArgumentException("Full name cannot be null or empty");
        }
        this.fullName = fullName;
    }

    public void setDeathYear(Integer deathYear) {
        if (deathYear != null && deathYear < birthYear) {
            throw new IllegalArgumentException("Death year cannot be before birth year");
        }
        this.deathYear = deathYear;
    }

    // Computed methods
    public boolean isAlive() {
        return deathYear == null;
    }

    public int ageIn(int year) {
        if (year < birthYear) {
            throw new IllegalArgumentException("Year cannot be before birth year");
        }
        return year - birthYear;
    }

    public int getCurrentAge() {
        return ageIn(java.time.Year.now().getValue());
    }

    // Relationship management
    public void addParent(Person parent) {
        if (parent == null) throw new IllegalArgumentException("Parent cannot be null");
        if (parents.size() >= 2) throw new IllegalArgumentException("Cannot have more than 2 parents");
        if (parents.contains(parent)) throw new IllegalArgumentException("Parent already added");
        if (wouldCreateCycle(parent)) throw new IllegalArgumentException("Adding parent would create cycle");

        parents.add(parent);
        if (!parent.children.contains(this)) {
            parent.children.add(this);
        }
    }

    public void addChild(Person child) {
        if (child == null) throw new IllegalArgumentException("Child cannot be null");
        if (child.parents.size() >= 2) throw new IllegalArgumentException("Child already has 2 parents");

        child.addParent(this);
    }

    public void marry(Person spouse, int year) {
        if (spouse == null) throw new IllegalArgumentException("Spouse cannot be null");
        if (year < birthYear || (spouse.birthYear > year)) {
            throw new IllegalArgumentException("Marriage year must be after both persons' birth years");
        }
        if (!canMarry() || !spouse.canMarry()) {
            throw new IllegalArgumentException("One or both persons cannot marry");
        }
        if (this.marriage != null && this.marriage.isActive()) {
            throw new IllegalArgumentException("Person is already married");
        }
        if (spouse.marriage != null && spouse.marriage.isActive()) {
            throw new IllegalArgumentException("Spouse is already married");
        }

        this.marriage = new Marriage(this, spouse, year);
        spouse.marriage = this.marriage;
    }

    public void divorce(int year) {
        if (marriage == null) throw new IllegalArgumentException("Not married");
        marriage.divorce(year);
    }

    private boolean wouldCreateCycle(Person potentialParent) {
        return isDescendantOf(potentialParent);
    }

    private boolean isDescendantOf(Person person) {
        if (this.equals(person)) return true;
        for (Person parent : parents) {
            if (parent.isDescendantOf(person)) return true;
        }
        return false;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Person)) return false;
        Person person = (Person) o;
        return Objects.equals(id, person.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return String.format("%s %s (b.%d%s)", id, fullName, birthYear,
                deathYear != null ? " d." + deathYear : "");
    }
}