package Pokemons;

import ru.ifmo.se.pokemon.*;
import Moves.PhysicalMoves.RockTomb;
import Moves.StatusMoves.Confide;

public class Swinub extends Pokemon{
    public Swinub(String name, int level) {
        super(name, level);
        super.setType(Type.ICE, Type.GROUND);
        super.setStats(50, 50, 40, 30, 30, 50);
        setMove(new RockTomb(), new Confide());
    }
}
