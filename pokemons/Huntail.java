package pokemons;

import moves.Ice_Fang;
import ru.ifmo.se.pokemon.Pokemon;

public final class Huntail extends Clamperl {
    public Huntail(String name, int level){
        super(name, level);
        setStats(55, 104, 105, 94, 75, 52);
        addMove(new Ice_Fang());
    }
}
