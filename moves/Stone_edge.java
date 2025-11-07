package moves;

import ru.ifmo.se.pokemon.*;

public final class Stone_edge extends PhysicalMove {
    public Stone_edge() {
        super(Type.ROCK, 100, 80);
    }

    @Override
    protected void applySelfEffects(Pokemon pokemon){
        pokemon.setMod(Stat.SPEED,4);
    }

    @Override
    protected String describe() {
        return "бросает в противника кристаллы метамфитамина!";
    }
}
