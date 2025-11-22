package moves;

import ru.ifmo.se.pokemon.SpecialMove;
import ru.ifmo.se.pokemon.Type;

public final class VacuumWave  extends SpecialMove {
    public VacuumWave() {
        super(Type.FIGHTING, 40, 100);
        this.priority = 1; // Vacuum Wave deals damage and has a priority of +1.
    }

    @Override
    protected String describe() {
        return "использует Vacuum Wave";
    }
}