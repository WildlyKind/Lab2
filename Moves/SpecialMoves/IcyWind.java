package Moves.SpecialMoves;

import ru.ifmo.se.pokemon.*;

public final class IcyWind extends SpecialMove{
    public IcyWind() {
        super(Type.ELECTRIC, 55, 95);
    }

    @Override
    //protected void applyOppEffects(Pokemon p){
        //p.setMod(Stat.SPEED, -1);
        //int hp = (int) p.getHP(); 
        //p.setMod(Stat.HP, +100);
    //}

    protected void applyOppDamage(Pokemon def, double damage) {
        def.setMod(Stat.HP, (int) def.getHP()+1);
    }


    @Override
    protected String describe() {
        return "Использует Ice Wind";
    }
}
