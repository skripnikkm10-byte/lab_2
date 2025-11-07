package moves;

import ru.ifmo.se.pokemon.*;

public final class Scald extends SpecialMove {
    public Scald() {
        super(Type.WATER, 80, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon pokemon) {
        if (!pokemon.hasType(Type.FIRE)) {
            Effect eff = new Effect();
            eff.chance(30);
            if (eff.success()) {
                Effect.burn(pokemon);
            }
        }
    }

    @Override
    protected String describe() {
        return "выпускает в противника струю кипящей воды!";
    }
}
