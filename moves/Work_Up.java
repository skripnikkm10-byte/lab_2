package moves;

import ru.ifmo.se.pokemon.*;

public final class Work_Up extends StatusMove{
    public Work_Up(){
        super(Type.NORMAL, 0, 100);
    }
    @Override
    protected void applySelfEffects(Pokemon pokemon){
        pokemon.setMod(Stat.ATTACK, 1);
        pokemon.setMod(Stat.SPECIAL_ATTACK, 1);
    }
    @Override
    protected boolean checkAccuracy(Pokemon var1, Pokemon var2) {
        return true;
    }
    @Override
    protected String describe() {
        return "усиливает себя!";
    }
    }
