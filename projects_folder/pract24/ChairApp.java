package pract24;

interface Chair { void sitOn(); }
class VictorianChair implements Chair { public void sitOn() { System.out.println("Викторианский стул"); } }
class ModernChair implements Chair { public void sitOn() { System.out.println("Многофункциональный стул"); } }
class MagicChair implements Chair { public void sitOn() { System.out.println("Магический стул"); } }

interface ChairFactory { Chair createChair(); }
class VictorianFactory implements ChairFactory { public Chair createChair() { return new VictorianChair(); } }
class ModernFactory implements ChairFactory { public Chair createChair() { return new ModernChair(); } }
class MagicFactory implements ChairFactory { public Chair createChair() { return new MagicChair(); } }

class Client {
    private Chair chair;
    public Client(ChairFactory f) { this.chair = f.createChair(); }
    public void sit() { chair.sitOn(); }
}

public class ChairApp {
    public static void main(String[] args) {
        new Client(new VictorianFactory()).sit();
        new Client(new ModernFactory()).sit();
        new Client(new MagicFactory()).sit();
    }
}