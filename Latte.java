public class Latte extends Coffee {
    public Latte(CoffeeMachine machine) {
        super(machine);
    }

    @Override
    public void brew(int price) {
        machine.makeCoffee("Latte", price);
    }
}
