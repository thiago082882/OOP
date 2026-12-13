package encapsulation;


public class Citizen {
    private String name;
    private String brithdate;
    private int pin;

    public Citizen(String name, String brithdate, int pin) {
        this.name = name;
        this.brithdate = brithdate;
        this.pin = pin;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBrithdate(int pin) {
        if (pin == this.pin) {
            return brithdate;
        } else {
            return "Dado privado";
        }
    }
}
