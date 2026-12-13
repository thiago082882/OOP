package main;

import abstraction.BasicPhone;
import abstraction.Phone;
import abstraction.SonPhone;
import encapsulation.Citizen;
import inheritance.NaturalizedCitizen;
import polimorphism.Smartphone;


public class POO {
    public static void main(String[] args) {
        Person person = new Person(); //Classe: Person
        person.name = "Thiago"; //Objeto: person
        person.introduce();

        // Encapsulation
        Citizen citizen = new Citizen("Laura", "22/03/1998", 1234);
        citizen.setName("Leonor");
        System.out.println(citizen.getBrithdate(1234));

        // Encipher
        NaturalizedCitizen naturalizedCitizen = new NaturalizedCitizen("Alberto", "03/11/2001", 0000,
                "Venezuela");
        naturalizedCitizen.setCountryOrigin("Guatemala");
        System.out.println(naturalizedCitizen.getName() + " de " + naturalizedCitizen.getCountryOrigin());

        // Abstraction
        BasicPhone basicPhone = new BasicPhone();
        basicPhone.dial();
        SonPhone sonPhone = new BasicPhone();
        sonPhone.callMom();

        // Polymorphism
        callPhone(basicPhone);
        Smartphone smartphone = new Smartphone();
        smartphone.dial();
        callPhone(smartphone);
    }

    private static void callPhone(Phone phone) {
        phone.call();
    }
}
