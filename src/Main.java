public class Main {
    public static void main(String[] args) {
        FamilyTree familyTree = new FamilyTree();
        CLI cli = new CLI(familyTree);
        cli.start();
    }
}