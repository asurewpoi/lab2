package pokemons;

import moves.Astonish;

public class Lampent extends Litwick {
        public Lampent(String name, int level) {
        super(name, level);
        super.setStats(60,40,60,95,60,55);
        super.addMove(new Astonish());
    }
}