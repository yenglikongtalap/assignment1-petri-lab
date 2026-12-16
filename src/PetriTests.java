public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS: " + name);
        } else {
            failed++;
            System.out.println("FAIL: " + name);
        }
    }

    public static void main(String[] args) {
        // Normal cases
        Microbe b = new Microbe("Bob", "E.coli", 90, 1.0);
        check("normal constructor and metabolism", b.getEnergy() == 90 && b.metabolism() == 3 && b.isAlive());
        Microbe daughter = b.divide();
        check("normal division halves energy and increments generation",
                b.getEnergy() == 45 && daughter != null && daughter.getEnergy() == 45
                        && daughter.getGeneration() == 2 && daughter.getName().equals("Bob-g2"));
        check("eat increases energy normally", b.eat(20) && b.getEnergy() == 65);

        // Boundary cases
        Microbe edge = new Microbe("Edge", "Spore", 0, 0.5);
        check("energy 0 stays alive until first live()", edge.isAlive() && edge.getEnergy() == 0);
        edge.live();
        check("live() at 0 energy sets energy 0 and alive false", !edge.isAlive() && edge.getEnergy() == 0);
        Microbe cap = new Microbe("Cap", "Spore", 80, 1.0);
        check("eat caps energy at 100 without overflow", cap.eat(Integer.MAX_VALUE) && cap.getEnergy() == 100);

        // Invalid cases
        Microbe bad = new Microbe("", "  ", 500, Double.NaN);
        check("invalid constructor values replaced with defaults",
                bad.getName().equals("microbe") && bad.getSpecies().equals("unknown")
                        && bad.getEnergy() == 50 && bad.getSize() == 1.0);
        check("invalid setName and setSize rejected", !bad.setName("   ") && !bad.setSize(15.0) && !bad.setSize(Double.NaN));
        check("dead microbe cannot eat and dish rejects null", !edge.eat(10) && !new PetriDish("D", 2).add(null));

        System.out.println("Passed: " + passed + ", Failed: " + failed);
    }
}