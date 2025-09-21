interface Drink {
    void serve();
}

class Coffee implements Drink {
    @Override
    public void serve() {
        System.out.println("Подан кофе");
    }
}

class Tea implements Drink {
    @Override
    public void serve() {
        System.out.println("Подан чай");
    }
}

class Juice implements Drink {
    @Override
    public void serve() {
        System.out.println("Подан сок");
    }
}

interface DrinkFactory {
    Drink createDrink();
}

class CoffeeFactory implements DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Coffee();
    }
}

class TeaFactory implements DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Tea();
    }
}

class JuiceFactory implements DrinkFactory {
    @Override
    public Drink createDrink() {
        return new Juice();
    }
}
