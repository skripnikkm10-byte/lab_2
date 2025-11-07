package moves;

import ru.ifmo.se.pokemon.*;

public final class Swagger extends StatusMove{
    public Swagger(){
        super(Type.NORMAL, 0, 100);
    }
    @Override
    protected void applyOppEffects (Pokemon pokemon) {
        Effect.confuse(pokemon);
        pokemon.setMod(Stat.ATTACK, 2);
    }

    @Override
    protected String describe(){
        return "накладывает на противника эффект растерянности и увеличивает его атаку на 2 ступени!";
    }
}
