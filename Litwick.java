package pokemons;

import moves.ShadowBall;
import moves.Confide;
import ru.ifmo.se.pokemon.*;

public class Litwick extends Pokemon {
    public Litwick(String name, int level) {
        super(name, level);
        super.setType(Type.GHOST, Type.FIRE);
        super.setStats(50,30,55,65,55,20);
        super.setMove(new Confide(), new ShadowBall());
    }
}
