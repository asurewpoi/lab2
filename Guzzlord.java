package pokemons;

import moves.AirSlash;
import moves.RazorLeaf;
import moves.VacuumWave;
import moves.XScissor;
import ru.ifmo.se.pokemon.*;

public final class Guzzlord extends Pokemon {
    public Guzzlord(String name, int level){
        super(name, level);
        super.setType(Type.DARK, Type.DRAGON);
        super.setStats(223, 101, 53, 97, 53, 43);
        super.setMove(new AirSlash(), new RazorLeaf(), new XScissor(), new VacuumWave());
    }
}