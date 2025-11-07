package moves;

import ru.ifmo.se.pokemon.*;

public final class Ancient_power extends SpecialMove {
    public Ancient_power(){
        super(Type.ROCK, 60,100);
    }
    @Override
    protected void applySelfEffects(Pokemon pokemon){
        Effect eff = new Effect();
        eff.chance(10);
        if (eff.success()){
            pokemon.setMod(Stat.ATTACK, 1);
            pokemon.setMod(Stat.DEFENSE, 1);
            pokemon.setMod(Stat.SPECIAL_ATTACK, 1);
            pokemon.setMod(Stat.SPECIAL_DEFENSE, 1);
            pokemon.setMod(Stat.SPEED, 1);
        }

    }

    @Override
    protected String describe() {
        return "Наполняется силой кладмена!";
    }
}
