public class Adult extends Person {
    public Adult(String id, String fullName, Gender gender, int birthYear, Integer deathYear) {
        super(id, fullName, gender, birthYear, deathYear);
    }

    @Override
    public boolean canMarry() {
        return getCurrentAge() >= 18 && isAlive();
    }

    @Override
    public String getLifeStage() {
        int age = getCurrentAge();
        if (age >= 65) return "Senior";
        else if (age >= 30) return "Middle-aged";
        else return "Young adult";
    }
}