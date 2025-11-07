package moves;

import ru.ifmo.se.pokemon.*;

public final class Ember extends SpecialMove{
    public Ember(){
        super(Type.FIRE, 40,100);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon){
        if(!pokemon.hasType(Type.FIRE)){
            Effect eff = new Effect();
            eff.chance(10);
            if (eff.success()){
                Effect.burn(pokemon);
            }
        }
    }
    @Override
    protected String describe(){
        return "поджегает противника!";
    }
}
