
import behavioral.ChainOfResponsibility.*;
import behavioral.Command.*;
import behavioral.Observer2.RObserver1;
import behavioral.Observer2.RObserver2;
import behavioral.Observer2.Weather;
import behavioral.Strategy.*;
import combined.ObserverCommandState.Command.CommandInvoker;
import combined.ObserverCommandState.Command.TurnOnLightCommand;
import combined.ObserverCommandState.Event.EventBus;
import combined.ObserverCommandState.Event.HomeEventListener;
import combined.ObserverCommandState.Event.MotionSensor;
import combined.ObserverCommandState.smartlight.SmartLight;
import creational.Builder.BuilderUsage;
import creational.Factory.RoadDelivery;
import creational.Factory.SeaDelivery;
import creational.FactoryV2.IOSApplication;
import creational.FactoryV2.WindowsApplication;
import creational.Singleton.SingletonEnum;
import creational.Singleton.Singleton_lock;
import creational.Singleton.Singleton;
import structural.Adapter.AdapterPrinter;
import structural.Adapter.LegacyPrinter;
import structural.Bridge.Blue;
import structural.Bridge.Square;
import structural.Decorator.EmailNotifier;
import structural.Decorator.SmsDecorator;
import structural.Decorator.WhatsappDecorator;
import creational.BuilderV2.Coffee;
import creational.BuilderV2.CoffeeBuilder;

import java.util.*;

public class Main {
    public static void main(String[] args) {


     /*
     CREATIONAL - flexibility and reuse
     Help control how and when objects are instantiated.
     Singleton - Single instance
     Builder - Construciing complex objects
     Same method creates different variations of an object.
     Factory - instead 'new', using method for creating an object
     why?
     - you can override that method and decide which object to be created for a specific task
     example: Delivery -> road or sea; you don't want to create truck object for over sea delivery
     createTransport() -> boat or truck



     STRUCTURAL

     Facade - hides low level implementations, leaves high level methods
      */


        Singleton first = Singleton.getInstance("Hello");
//        System.out.println(first.getData());
        Singleton sec = Singleton.getInstance("Test");
        System.out.println(sec.getData());

        SingletonEnum.INSTANCE.doIt();

        Singleton_lock inst = Singleton_lock.getInstance();
        Singleton_lock inst2 = Singleton_lock.getInstance();
        System.out.println(inst);
        System.out.println(inst2);

        //Adapter
        LegacyPrinter lp = new LegacyPrinter();
        AdapterPrinter ap = new AdapterPrinter(lp);
        ap.print();





        //Factory

        BuilderUsage b1 = new BuilderUsage.Builder()
                .setFirst("First")
                //.setSecond("Second")
                .setThird("Third").build();
        b1.display();


        RoadDelivery r1 = new RoadDelivery();
        r1.createTransport().deliver();
        SeaDelivery r2 = new SeaDelivery();
        r2.createTransport().deliver();

        WindowsApplication w1 = new WindowsApplication();
        w1.createButton().onClick();
        IOSApplication ios = new IOSApplication();
        ios.createButton().onClick();

        //Bridge
        Blue colorBlue = new Blue();
        Square square = new Square(colorBlue);
        square.draw();
        String colorName = square.getColor().getColorName();
        System.out.println(colorName);

        //Behavioral - Observer

//        WeatherSubject ws = new WeatherSubject();
//        Observer realObserver = new RealObserver();
//        Observer realObserver2 = new RealObserver2();
//        ws.addObserver(realObserver);
//        ws.addObserver(realObserver2);
//        // Simulating weather change
//        ws.setWeather("Sunny");
//

    Weather weather = new Weather();
    //weather.setWeather("");
        weather.setWeather("Sunny");
        RObserver1 ro1 = new RObserver1();
        RObserver2 ro2 = new RObserver2();
//        weather.notifyObserver();
        weather.addObserver(ro1);
        weather.addObserver(ro2);
        //weather.removeObserver(ro2);
        weather.notifyObserver();

        //Behavioral - > ChainOfResponsibility

        Handler hSenior = new SeniorHandler();
        Handler hMid = new MidHandler();
        Handler hJunior = new JuniorHandler();
        Request request = new Request(RequestLevel.MEDIUM,"Do some work.");

        hJunior.setNext(hMid);
        hSenior.setPrevDev(hMid);
        hMid.setNext(hSenior);
        hMid.setPrevDev(hJunior);

        hSenior.handle(request);

        //Behavioral - Strategy
        Payment crypto = new CryptoPayment();
        Payment card = new CardPayment();
        Payment paypal = new PaypalPayment();
        PaymentService paymentService = new PaymentService();
        paymentService.setPayment(crypto);
        paymentService.checkout(10.0);
        paymentService.setPayment(card);
        paymentService.checkout(10.0);
        paymentService.setPayment(paypal);
        paymentService.checkout(10.0);

        //crypto.pay(10);
        //card.pay(10);
        //paypal.pay(10);

        Client client = new Client();
        Restaurant restaurant = new Restaurant();

        Waiter waiter1 = new Waiter(restaurant.getChef());
        restaurant.hireWaiter(waiter1);
        Table table = new Table("table1");

        restaurant.addTable(table);
        restaurant.assignWaiterToTable(table,waiter1);



        restaurant.assignClientToTable(table,client);



        client.makeOrder(List.of("someFood1","someFood2"));

//Decorator - Structural
        // idea: to add behaviors by wrapping the original object with decorators

        EmailNotifier notifier =new EmailNotifier();
        SmsDecorator sms = new SmsDecorator(notifier);
        WhatsappDecorator ws = new WhatsappDecorator(sms);

        ws.send("Hello world from server.");

//        Notifier notifier = new WhatsappDecorator(
//                new SmsDecorator(
//                        new EmailNotifier()
//                )
//        );
//
//        notifier.send("Hello world from server.");

////Builder -> Coffee
//        CoffeeBuilder cf= new CoffeeBuilder();
//        cf.addMilk();
//        cf.makeHot();
//        cf.addSugar();
//        Coffee madeCoffee = cf.build();
//        madeCoffee.display();

        // happens since each method returns void and cannot use chain methods

        // fix by returning CoffeeBuilder

        Coffee coffee = new CoffeeBuilder()
                .addMilk()
                .addSugar()
                .makeHot()
                .build();

        coffee.display();



        //combined
        SmartLight light = new SmartLight();
        light.turnOn();
        light.turnOn();
        light.turnOff();
        light.turnOff();

//
//        SmartLight l = new SmartLight();
//        TurnOnLightCommand turnOn = new TurnOnLightCommand(l);
//        CommandInvoker invoker = new CommandInvoker();
//
//        invoker.executeCommand(turnOn);

    //Event-driven smart home: Observer add


        SmartLight l = new SmartLight();
        TurnOnLightCommand turnOn = new TurnOnLightCommand(l);
        CommandInvoker invoker = new CommandInvoker();

        EventBus eBus=new EventBus();
        HomeEventListener listener = new HomeEventListener(invoker,turnOn);
        eBus.subscribe(listener);
        MotionSensor sensor = new MotionSensor(eBus);
        sensor.detectsMotion();

//        invoker.executeCommand(turnOn);




    }


}