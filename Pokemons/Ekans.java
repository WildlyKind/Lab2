package Pokemons;

import Moves.PhysicalMoves.BrutalSwing;
import Moves.SpecialMoves.DarkPulse;
import Moves.StatusMoves.Leer;
import ru.ifmo.se.pokemon.*;

public class Ekans extends Pokemon{
    public Ekans(String name, int level) {
        super(name, level);
        super.setType(Type.POISON);
        super.setStats(35, 60, 44, 40, 54, 55);
        setMove(new DarkPulse(), new BrutalSwing(), new Leer());
    }
}
