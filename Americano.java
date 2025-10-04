public class Americano extends Coffee {
    public Americano(CoffeeMachine machine) {
        super(machine);
    }

    @Override
    public void brew(int price) {
        machine.makeCoffee("Americano", price);
    }
}
