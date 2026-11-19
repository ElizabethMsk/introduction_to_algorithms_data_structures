package pract24;
interface Chair {
    void sitOn();
}
class VictorianChair implements Chair {
    public void sitOn() { System.out.println("Сидеть на Викторианском стуле"); }
}
class ModernChair implements Chair {
    public void sitOn() { System.out.println("Сидеть на Многофункциональном стуле"); }
}
class MagicChair implements Chair {
    public void sitOn() { System.out.println("Сидеть на Магическом стуле"); }
    public void disappear() { System.out.println("Стул исчез!"); }
}
interface ChairFactory {
    Chair createChair();
}
class VictorianFactory implements ChairFactory {
    public Chair createChair() { return new VictorianChair(); }
}
class ModernFactory implements ChairFactory {
    public Chair createChair() { return new ModernChair(); }
}

class MagicFactory implements ChairFactory {
    public Chair createChair() { return new MagicChair(); }
}
class Client {
    private Chair chair;

    public Client(ChairFactory factory) {
        this.chair = factory.createChair();
    }
    public void sit() {
        chair.sitOn();
    }
}
public class ChairApp {
    public static void main(String[] args) {
        Client client1 = new Client(new VictorianFactory());
        client1.sit();
        Client client2 = new Client(new ModernFactory());
        client2.sit();
        Client client3 = new Client(new MagicFactory());
        client3.sit();
    }
}