public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Dish-1", 15);
        Microbe invalid = new Microbe("   ", "E.coli", 500, -3.0);
        System.out.println("Invalid input check -> " + invalid);
        dish.add(invalid);
        Microbe m1 = new Microbe("Yenglik", "E.coli", 85, 1.0);
        Microbe m2 = new Microbe("Spike", "Bacillus", 70, 2.5);
        Microbe m3 = new Microbe("Nova", "E.coli", 60, 1.5);
        Microbe m4 = new Microbe("Rex", "Bacillus", 50, 3.0);
        Microbe m5 = new Microbe("Lumi", "E.coli", 40, 1.0);
        dish.add(m1);
        dish.add(m2);
        dish.add(m3);
        dish.add(m4);
        dish.add(m5);
        for (int t = 1; t <= 9; t++) {
            if (t == 1) {
                dish.feedAll(20);
            } else if (t == 2) {
                dish.feedAll(15);
            }
            dish.tick();
            dish.removeDead();
            dish.printReport();
        }

        System.out.println();
        System.out.println("Final dish: " + dish);
        System.out.println("Strongest microbe: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}