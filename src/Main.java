public class Main {
    public static void main(String[] args) {
        Microbe broken = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + broken);
        System.out.println();

        PetriDish dish = new PetriDish("Dish A", 12);
        dish.add(new Microbe("Айдос", "E.coli", 90, 1.0));
        dish.add(new Microbe("Titan", "Bacillus", 40, 4.0));
        dish.add(new Microbe("Alpha", "E.coli", 70, 1.0));
        dish.add(new Microbe("Beta", "Coccus", 65, 1.2));
        dish.add(new Microbe("Gamma", "Bacillus", 55, 1.5));

        dish.printReport();
        System.out.println();

        for (int t = 1; t <= 10; t++) {
            if (t <= 4) {
                dish.feedAll(12);
            }

            int born = dish.tick();
            System.out.println("Tick " + t + " | Born: " + born);
            dish.printReport();

            int removed = dish.removeDead();
            if (removed > 0) {
                System.out.println("Removed dead: " + removed);
            }
            System.out.println();
        }

        System.out.println(dish);
        Microbe best = dish.strongest();
        if (best != null) {
            System.out.println("Strongest: " + best);
        } else {
            System.out.println("Strongest: none (all microbes are dead)");
        }
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
