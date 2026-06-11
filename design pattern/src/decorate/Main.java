package decorate;

public class Main {
    public static void main(String[] args) {

        Coffee coffee = new SimpleCoffee();

        coffee = new MilkDecorator(coffee);
        coffee = new SugarDecorator(coffee);
        coffee = new MilkDecorator(coffee);

        System.out.println("Total Cost: " + coffee.cost());
    }
}