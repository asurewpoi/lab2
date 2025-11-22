package moves;

import ru.ifmo.se.pokemon.PhysicalMove;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Stat;
import ru.ifmo.se.pokemon.Type;

public final class LeechLife extends PhysicalMove {
    public LeechLife() {
        super(Type.BUG, 80, 100);
    }

    // the user will recover 50% of the HP drained
    @Override
    protected void applySelfDamage(Pokemon att, double damage) {
        double healAmount = damage * 0.5;
        att.setMod(Stat.HP, (int) -healAmount);
    }

    @Override
    protected String describe(){
        return "использует Leech Life";
    }
}