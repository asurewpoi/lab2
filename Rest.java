package moves;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.StatusMove;
import ru.ifmo.se.pokemon.Type;

public final class Rest extends StatusMove {
    public Rest() {
        super(Type.PSYCHIC, 0, 100);
    }

    // User sleeps for 2 turns, but user is fully healed.
    @Override
    protected void applySelfEffects(Pokemon p) {
        p.restore();
        Effect sleepEffect = new Effect().turns(2);
        sleepEffect.sleep(p);
    }

    @Override public String describe() {
        return "применяет Rest";
    }
}