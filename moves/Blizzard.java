package moves;

import ru.ifmo.se.pokemon.*;

public final class Blizzard extends SpecialMove {
    public Blizzard() {
        super(Type.ICE, 110, 70);
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        Effect eff = new Effect();
        eff.chance(10);
        if (eff.success()) {
            Effect.freeze(pokemon);
        }
    }

    @Override
    protected String describe() {
        return "вызывает метель!";
    }
}
