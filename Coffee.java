public abstract class Coffee {
    protected CoffeeMachine machine;

    protected Coffee(CoffeeMachine machine) {
        this.machine = machine;
    }

    public abstract void brew(int price);
}
