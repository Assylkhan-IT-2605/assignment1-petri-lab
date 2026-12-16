public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;

    public PetriDish(String label, int capacity) {
        this.label = (label == null || label.isBlank()) ? "dish" : label;
        int cap = (capacity >= 1 && capacity <= 100) ? capacity : 10;
        this.slots = new Microbe[cap];
        this.count = 0;
        this.tickNumber = 0;
    }

    public String getLabel() { return label; }
    public int getCount() { return count; }
    public int getTickNumber() { return tickNumber; }
    public int getCapacity() { return slots.length; }

    public boolean add(Microbe m) {
        if (m == null || count >= slots.length) return false;
        slots[count++] = m;
        return true;
    }

    public Microbe get(int index) {
        if (index >= 0 && index < count) return slots[index];
        return null;
    }

    public void feedAll(int portion) {
        for (int i = 0; i < count; i++) {
            slots[i].eat(portion);
        }
    }

    public int tick() {
        tickNumber++;
        int before = count;

        for (int i = 0; i < before; i++) {
            slots[i].live();
        }

        // Try to divide
        int daughters = 0;
        for (int i = 0; i < before; i++) {
            Microbe child = slots[i].divide();
            if (child != null && add(child)) {
                daughters++;
            }
        }
        return daughters;
    }

    public int countAlive() {
        int n = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) n++;
        }
        return n;
    }

    public Microbe strongest() {
        Microbe best = null;
        for (int i = 0; i < count; i++) {
            Microbe m = slots[i];
            if (m.isAlive() && (best == null || m.getEnergy() > best.getEnergy())) {
                best = m;
            }
        }
        return best;
    }

    public double averageEnergy() {
        int alive = 0;
        long sum = 0;
        for (int i = 0; i < count; i++) {
            if (slots[i].isAlive()) {
                sum += slots[i].getEnergy();
                alive++;
            }
        }
        return alive == 0 ? 0.0 : (double) sum / alive;
    }

    //exclude dead microbes
    public int removeDead() {
        int removed = 0;
        int write = 0;
        for (int read = 0; read < count; read++) {
            if (slots[read].isAlive()) {
                slots[write++] = slots[read];
            } else {
                removed++;
            }
        }
        for (int i = write; i < count; i++) {
            slots[i] = null;
        }
        count = write;
        return removed;
    }

    public void printReport() {
        System.out.printf("--- %s | tick %d | %d alive / %d in dish (capacity %d) ---%n",
                label, tickNumber, countAlive(), count, slots.length);
        for (int i = 0; i < count; i++) {
            System.out.println("  " + slots[i]);
        }
    }

    @Override
    public String toString() {
        return String.format("%s: %d/%d microbes, %d alive, avg energy %.1f",
                label, count, slots.length, countAlive(), averageEnergy());
    }
}