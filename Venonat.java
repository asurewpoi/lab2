package pokemons;

import moves.Confide;
import moves.LeechLife;
import moves.Rest;
import ru.ifmo.se.pokemon.*;

public class Venonat extends Pokemon {
    public Venonat(String name, int level){
        super(name, level);
        super.setType(Type.BUG, Type.POISON);
        super.setStats(60, 55, 50, 40, 55, 45);
        super.setMove(new LeechLife(), new Rest(), new Confide());
    }
}