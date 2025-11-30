package Moves.StatusMoves;

import ru.ifmo.se.pokemon.*;

public final class Leer extends StatusMove{
    public Leer() {
        super(Type.NORMAL, 0, 100);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        p.setMod(Stat.DEFENSE, -1);
    }

    @Override
    protected String describe() {
        return "Использует Leer";
    }
}
