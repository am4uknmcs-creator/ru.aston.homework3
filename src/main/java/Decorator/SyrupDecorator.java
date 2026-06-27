package Decorator;

public class SyrupDecorator extends CoffeeDecorator {
    public SyrupDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return super.getDescription() + ", с сиропом";
    }

    @Override
    public double getCost() {
        return super.getCost() + 20.0; // Добавляем стоимость сиропа
    }
}
