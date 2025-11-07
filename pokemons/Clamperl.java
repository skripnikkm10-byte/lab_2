package pokemons;

import moves.Blizzard;
import moves.Scald;
import moves.Swagger;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Clamperl extends Pokemon {
    public Clamperl(String name, int level) {
        super (name, level);
        setType(Type.WATER);
        setStats(35, 64, 85, 74, 55, 32);
        setMove(new Blizzard(), new Swagger(), new Scald());
    }
}
