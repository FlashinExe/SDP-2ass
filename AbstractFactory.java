interface AbstractDrinkFactory {
    Drink createHotDrink();
    Drink createColdDrink();
}

class MorningDrinkFactory implements AbstractDrinkFactory {
    @Override
    public Drink createHotDrink() {
        return new Coffee();
    }

    @Override
    public Drink createColdDrink() {
        return new Juice();
    }
}

class EveningDrinkFactory implements AbstractDrinkFactory {
    @Override
    public Drink createHotDrink() {
        return new Tea();
    }

    @Override
    public Drink createColdDrink() {
        return new Juice();
    }
}
