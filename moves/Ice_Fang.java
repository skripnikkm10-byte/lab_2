package moves;

import ru.ifmo.se.pokemon.*;

public final class Ice_Fang extends PhysicalMove {
    public Ice_Fang() {
        super(Type.ICE, 65, 95);
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (!pokemon.hasType(Type.ICE)) {
            Effect eff1 = new Effect();
            eff1.chance(10);
            if (eff1.success()) {
                Effect.freeze(pokemon);
            }
            Effect eff2 = new Effect();
            eff2.chance(10);
            if (eff2.success()) {
                Effect.flinch(pokemon);
            }
        }
    }

    @Override
    protected String describe() {
        return "кусает своими ледяными клыками!";
    }
}
