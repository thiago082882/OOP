package abstraction;

public class BasicPhone extends Phone implements SonPhone {
    @Override
    public void dial() {
        System.out.println("Ligar para a mamãe...");
    }

    @Override
    public void callMom() {
        super.call();
        System.out.println("Mamãe!");
    }
}
