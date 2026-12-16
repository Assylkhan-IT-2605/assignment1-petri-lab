public class Main {
    public static void main(String[] args) {
        // Invalid microbe for demonstration
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 18);

        dish.add(new Microbe("Assylkhan", "E.coli", 70, 1.0));
        dish.add(new Microbe("Bob", "Bacillus", 90, 1.5));
        dish.add(new Microbe("Tiny", "E.coli", 40, 0.5));
        dish.add(new Microbe("Hungry", "Bacillus", 30, 2.5));
        dish.add(new Microbe("Champ", "E.coli", 85, 1.2));
        dish.add(invalid); // optional, doesnt count toward the 5

        for (int t = 0; t < 20; t++) {
            if (t < 4) {
                dish.feedAll(25);
            }
            int born = dish.tick();
            dish.printReport();
            System.out.println("  (daughters added this tick: " + born + ")");
            dish.removeDead();   // clean up dead ones
            System.out.println();
        }

        System.out.println(dish);
        Microbe strongest = dish.strongest();
        System.out.println("Strongest: " + (strongest != null ? strongest : "none"));
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
