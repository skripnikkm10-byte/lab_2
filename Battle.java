import pokemons.*;
import ru.ifmo.se.pokemon.*;

public class Battle {
    public static void main(String[] args){
        ru.ifmo.se.pokemon.Battle battle=new ru.ifmo.se.pokemon.Battle();
        Pokemon chimchar = new Chimchar("poki", 13);
        Pokemon clamperl = new Clamperl("poki", 40);
        Pokemon huntail = new Huntail("poki", 55);
        Pokemon infernape = new Infernape("poki", 65);
        Pokemon monferno = new Monferno("poki", 30);
        Pokemon regirock = new Regirock("poki", 60);

        battle.addFoe(chimchar);
        battle.addFoe(infernape);
        battle.addFoe(regirock);

        battle.addAlly(clamperl);
        battle.addAlly(huntail);
        battle.addAlly(monferno);
        battle.go();
    }
}
