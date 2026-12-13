package abstraction;


public abstract class Phone {
    public abstract void dial();

    public void call() {
        System.out.println("Ligando para...");
    }
}
