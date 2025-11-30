package Pokemons;

import Moves.PhysicalMoves.*;
import ru.ifmo.se.pokemon.*;

public final class Mamoswine extends Piloswine{
    public Mamoswine(String name, int level) {
        super(name, level);
        super.setType(Type.ICE, Type.GROUND);
        super.setStats(110, 130, 80, 70, 60, 80);
        addMove(new FuryAttack());
    }
    public void anser() {
        System.err.println("Mamoswine");
    }
}
