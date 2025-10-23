public class Minor extends Person {
    public Minor(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        super(id, fullName, gender, birthYear, deathYear);
    }

    @Override
    public boolean canMarry() {
        return false; // Minors cannot marry
    }

    @Override
    public String getLifeStage() {
        int age = getCurrentAge();
        if (age < 3) return "Toddler";
        else if (age < 13) return "Child";
        else return "Teenager";
    }
}