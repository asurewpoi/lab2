package pokemons;

import moves.Astonish;
import moves.EnergyBall;
import moves.ShadowBall;
import moves.Confide;
import ru.ifmo.se.pokemon.*;

    public final  class Chandelure extends Lampent {
    public Chandelure(String name, int level) {
        super(name, level);
        super.setStats(60,55,90,145,90,80);
        super.addMove(new EnergyBall());
    }
}