package Moves.StatusMoves;

import ru.ifmo.se.pokemon.*;

public final class Swagger extends StatusMove{
    public Swagger() {
        super(Type.NORMAL, 0, 85);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        Effect.confuse(p);
    }

    @Override
    protected void applySelfEffects(Pokemon p) {
        Effect e = new Effect().stat(Stat.ATTACK, 2);
        p.addEffect(e);
    }

    @Override
    protected String describe() {
        return "Использует Swagger";
    }
}
