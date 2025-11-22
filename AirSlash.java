package moves;

import ru.ifmo.se.pokemon.Effect;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public final class AirSlash extends SpecialMove {
    public AirSlash() {
        super(Type.FLYING, 75, 95);
    }

    // 30% chance of causing the target to flinch (if the target has not yet moved)
    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() < 0.3) {
            Effect.flinch(p);
        }
    }

    @Override
    protected String describe(){
        return "использует Air Slash";
    }
}