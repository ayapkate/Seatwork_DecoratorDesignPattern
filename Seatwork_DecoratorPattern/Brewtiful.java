public class Brewtiful {
    public static void main(String[] args) {
        // Black coffee alone
        Coffee order1 = new BlackCoffee();
        System.out.println(order1.getDescription() + " = ₱" + order1.getCost());
        // Black Coffee = ₱100.0

        // Black coffee + milk + caramel
        Coffee order2 = new CaramelSyrup(new Milk(new BlackCoffee()));
        System.out.println(order2.getDescription() + " = ₱" + order2.getCost());
        // Black Coffee, Milk, Caramel Syrup = ₱165.0

        // Fully loaded
        Coffee order3 = new WhippedCream(new Sugar(new CaramelSyrup(new Milk(new BlackCoffee()))));
        System.out.println(order3.getDescription() + " = ₱" + order3.getCost());
        // Black Coffee, Milk, Caramel Syrup, Sugar, Whipped Cream = ₱205.0
    }
}