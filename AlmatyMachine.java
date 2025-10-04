public class AlmatyMachine implements CoffeeMachine {
    @Override
    public void makeCoffee(String type, int price) {
        System.out.println("☕ AlmatyMachine: preparing " + type + " for " + price + " KZT");
    }
}
