package pokemons;

import moves.Ember;
import moves.Work_Up;
import ru.ifmo.se.pokemon.Pokemon;
import ru.ifmo.se.pokemon.Type;

public class Chimchar extends Pokemon {
    public Chimchar(String name, int level){
        super(name,level);
        setType(Type.FIRE);
        setStats(44, 58, 44, 58, 44, 61);
        setMove(new Ember(), new Work_Up());

    }
}
