package moves;

import ru.ifmo.se.pokemon.*;

public final class Rock_Slide extends PhysicalMove{
    public Rock_Slide(){
        super(Type.ROCK, 75,90);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon){
        Effect eff = new Effect();
        eff.chance(30);
        if (eff.success()){
            Effect.flinch(pokemon);
        }
    }
    @Override
    protected String describe(){
        return "метает в противника большой кристал метамфитамина!";
    }
    }
