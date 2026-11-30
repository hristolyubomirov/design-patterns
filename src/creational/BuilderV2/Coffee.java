package creational.BuilderV2;

public class Coffee {
    private final boolean milk;
    private final boolean sugar;
    private final boolean hot;

    protected Coffee(CoffeeBuilder coffeeBuilder){
        this.milk = coffeeBuilder.milk;
        this.sugar=coffeeBuilder.sugar;
        this.hot=coffeeBuilder.hot;
    }
    public void makeCoffee(){
        System.out.println("Coffee made.");
    }

    public void display(){
        System.out.println("Coffee: " + "hot: " + this.hot + " milk: " + this.milk +" sugar: " +this.sugar);
    }
}
