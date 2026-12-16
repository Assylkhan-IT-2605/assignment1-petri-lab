public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {passed++; System.out.println("PASS  " + name);
        } else {failed++; System.out.println("FAIL  " + name);
        }
    }

    public static void main(String[] args) {
        // normal cases
        Microbe m1 = new Microbe("Alice", "E.coli", 60, 1.0);
        check("normal name/species", m1.getName().equals("Alice") && m1.getSpecies().equals("E.coli"));
        check("normal energy/size", m1.getEnergy() == 60 && m1.getSize() == 1.0);
        check("starts alive gen 1", m1.isAlive() && m1.getGeneration() == 1);

        // Boundary cases
        Microbe m2 = new Microbe("Bob", "B", 0, 0.5);
        check("energy 0 is valid", m2.getEnergy() == 0 && m2.isAlive());
        check("size 0.5 boundary", m2.getSize() == 0.5);
        Microbe m3 = new Microbe("Max", "X", 100, 10.0);
        check("energy 100 / size 10.0", m3.getEnergy() == 100 && m3.getSize() == 10.0);

        // Invalid cases
        Microbe bad = new Microbe(null, "   ", 150, -1.0);
        check("null/blank name → microbe", bad.getName().equals("microbe"));
        check("blank species → unknown", bad.getSpecies().equals("unknown"));
        check("out-of-range energy → 50", bad.getEnergy() == 50);
        check("out-of-range size → 1.0", bad.getSize() == 1.0);

        //Extra useful checks
        check("setName blank fails", !bad.setName("   "));
        check("setSize NaN fails", !bad.setSize(Double.NaN));
        check("eat on dead fails", !bad.eat(10) == false); // still alive
        bad.live(); // energy 50 → metabolism 3 → 47
        check("metabolism of size 1.0", bad.metabolism() == 3);

        Microbe rich = new Microbe("Rich", "E.coli", 90, 1.0);
        Microbe child = rich.divide();
        check("divide produces daughter", child != null);
        check("parent energy halved", rich.getEnergy() == 45);
        check("daughter gen = parent+1", child.getGeneration() == 2);

        PetriDish d = new PetriDish("Test", 3);
        d.add(new Microbe("A", "X", 90, 1));
        d.add(new Microbe("B", "Y", 90, 1));
        d.add(new Microbe("C", "Z", 90, 1));
        check("full dish rejects add", !d.add(new Microbe("D", "W")));
        check("capacity defaulting", new PetriDish("X", 0).getCapacity() == 10);

        System.out.println();
        System.out.println("Passed: " + passed + "   Failed: " + failed);
    }
}