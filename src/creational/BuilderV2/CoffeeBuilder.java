package creational.BuilderV2;

public class CoffeeBuilder {

    protected boolean milk;
    protected boolean sugar;
    protected boolean hot;

    public CoffeeBuilder addMilk(){
        this.milk = true;
        return this;
    }
    public CoffeeBuilder addSugar(){
        this.sugar=true;
        return this;
    }
    public CoffeeBuilder makeHot(){
        this.hot=true;
        return this;
    }

    public Coffee build(){
        return new Coffee(this);
    }


}
