public class Main {
    public static void main(String[] args) {
        CoffeeMachine almaty = new AlmatyMachine();
        CoffeeMachine astana = new AstanaMachine();

        Coffee latte = new Latte(almaty);
        Coffee americano = new Americano(astana);

        latte.brew(1200);
        americano.brew(900);

        Coffee anotherLatte = new Latte(astana);
        anotherLatte.brew(1500);
    }
}
