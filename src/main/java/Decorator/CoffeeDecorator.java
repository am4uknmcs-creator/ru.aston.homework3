package Decorator;

public abstract class CoffeeDecorator implements Coffee {
    protected Coffee decoratedCoffee; // Ссылка на оборачиваемый объект

    public CoffeeDecorator(Coffee coffee) {
        this.decoratedCoffee = coffee;
    }

    @Override
    public String getDescription() {
        return decoratedCoffee.getDescription();
    }

    @Override
    public double getCost() {
        return decoratedCoffee.getCost();
    }
}
