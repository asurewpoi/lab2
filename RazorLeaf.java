package moves;

import ru.ifmo.se.pokemon.PhysicalMove;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class RazorLeaf extends PhysicalMove {
    public RazorLeaf() {
        super(Type.GRASS, 55, 95);
    }

    // increased critical hit ratio (1⁄8 instead of 1⁄24)
    @Override
    protected double calcCriticalHit(Pokemon att, Pokemon def){
        if (Math.random() < 1d / 8d) {
            return 2.0;
        }
        return 1.0;
    }

    @Override
    protected String describe(){
        return "использует Razor Leaf";
    }
}
