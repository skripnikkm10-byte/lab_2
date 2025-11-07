package moves;

import ru.ifmo.se.pokemon.*;

public final class Slack_Off extends StatusMove{
    public Slack_Off(){
        super(Type.NORMAL, 0,100);
    }
    @Override
    protected void applySelfEffects(Pokemon pokemon){
        double maxHp = pokemon.getStat(Stat.HP);
        double curHp = pokemon.getHP();
        double heal = maxHp*0.5;
        if (maxHp<curHp+heal) {
            pokemon.setMod(Stat.HP, (int) heal);
        }
        else {
            pokemon.setMod(Stat.HP, (int) (maxHp-curHp));
        }
        }
    @Override
    protected boolean checkAccuracy(Pokemon var1, Pokemon var2) {
        return true;
    }
    @Override
    protected String describe(){
        return "решил перевести дух!";
    }
    }
