package Moves.PhysicalMoves;

import ru.ifmo.se.pokemon.*;

public final class FuryAttack extends PhysicalMove{
    public FuryAttack() {
        super(Type.NORMAL, 15, 85);
    }

    protected int getHits() {
        double r = Math.random();
        if (r < 0.375) return 2;
        if (r < 0.75) return 3;
        if (r < 0.875) return 4;
        return 5;
    }

    protected String describe() {
        return "Использует Fury Attack";
    }
}
