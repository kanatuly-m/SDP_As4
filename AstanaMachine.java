public class AstanaMachine implements CoffeeMachine {
    @Override
    public void makeCoffee(String type, int price) {
        System.out.println("☕ AstanaMachine: brewing " + type + " smoothly for " + price + " KZT");
    }
}
