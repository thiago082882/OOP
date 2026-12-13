package inheritance;

import encapsulation.Citizen;


public class NaturalizedCitizen extends Citizen {
    private String countryOrigin;

    public NaturalizedCitizen(String name, String brithdate, int pin, String countryOrigin) {
        super(name, brithdate, pin);
        this.countryOrigin = countryOrigin;
    }

    public String getCountryOrigin() {
        return countryOrigin;
    }

    public void setCountryOrigin(String countryOrigin) {
        this.countryOrigin = countryOrigin;
    }
}
