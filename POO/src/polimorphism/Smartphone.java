package polimorphism;

import abstraction.Phone;

public class Smartphone extends Phone {
    @Override
    public void dial() {
        System.out.println("Discando por comando de voz...");
    }

    @Override
    public void call() {
        System.out.println("Ligando pelo WhatsApp...");
    }
}
