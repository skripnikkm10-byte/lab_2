package pokemons;

import moves.Calm_Mind;
import ru.ifmo.se.pokemon.Pokemon;

public final class Infernape extends Monferno{
    public Infernape(String name, int level){
        super(name, level);
        setStats(76, 104, 71, 104, 71, 108);
        addMove(new Calm_Mind());
    }
}
