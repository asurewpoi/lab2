package pokemons;

import moves.SilverWind;

public final class Venomoth extends Venonat {
    public Venomoth(String name, int level){
        super(name, level);
        super.setStats(70,65,60,90,75,90);
        super.addMove(new SilverWind());
    }
}