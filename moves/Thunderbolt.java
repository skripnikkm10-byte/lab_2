package moves;

import ru.ifmo.se.pokemon.*;

public final class Thunderbolt extends SpecialMove {
    public Thunderbolt() {
        super(Type.ELECTRIC, 90, 100);
    }
    @Override
    protected void applyOppEffects(Pokemon pokemon){
        Effect eff = new Effect();
        eff.chance(10);
        if (eff.success()) {
            Effect.paralyze(pokemon);
        }
    }
    @Override
    protected String describe(){
        return "выпусает в противника пучёк молний!";
    }
}
