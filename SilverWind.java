package moves;

import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Stat;
import ru.ifmo.se.pokemon.Type;

public final class SilverWind extends SpecialMove {
    public SilverWind() {
        super(Type.BUG, 60, 100);
    }

    // 10% chance of raising all stats
    @Override
    protected void applySelfEffects(Pokemon p) {
        if (Math.random() < 0.1) {
            p.setMod(Stat.ATTACK, 1);
            p.setMod(Stat.DEFENSE, 1);
            p.setMod(Stat.SPECIAL_ATTACK, 1);
            p.setMod(Stat.SPECIAL_DEFENSE, 1);
            p.setMod(Stat.SPEED, 1);
        }
    }

    @Override
    protected String describe() {
        return "использует Silver Wind";
    }
}