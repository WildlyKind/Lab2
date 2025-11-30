package Moves.SpecialMoves;

import ru.ifmo.se.pokemon.*;

public final class Thunderbolt extends PhysicalMove{
    public Thunderbolt() {
        super(Type.ELECTRIC, 90, 100);
    }

    @Override
    protected void applyOppEffects(Pokemon p) {
        if (Math.random() <= 0.1) {
            Effect.paralyze(p);
        }
    }

    @Override
    protected String describe() {
        return "Использует Thunderbolt";
    }
}
