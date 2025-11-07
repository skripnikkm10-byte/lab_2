package pokemons;

import moves.Ancient_power;
import moves.Rock_Slide;
import moves.Stone_edge;
import moves.Thunderbolt;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public final class Regirock extends Pokemon {
    public Regirock(String name, int level) {
        super(name,level);
        setType(Type.ROCK);
        setStats(80,100, 200, 50, 100, 50);
        setMove(new Thunderbolt(), new Stone_edge(), new Ancient_power(), new Rock_Slide());

    }
}
