package lab2;

import ru.ifmo.se.pokemon.*;
import pokemons.*;

public class Main {
    public static void main(String[] args) {
        Battle b = new Battle();

        Venonat p1 = new Venonat("Венонат", 1);
        Guzzlord p2 = new Guzzlord("Газзлорд", 1);
        Venomoth p3 = new Venomoth("Веномос", 1);
        Litwick p4 = new Litwick("Литвик", 32);
        Lampent p5 = new Lampent("Лампент", 32);
        Chandelure p6 = new Chandelure("Канделюре", 32);

        b.addFoe(p1);
        b.addFoe(p2);
        b.addFoe(p3);
        b.addAlly(p4);
        b.addAlly(p5);
        b.addAlly(p6);

        b.go();
    }
}