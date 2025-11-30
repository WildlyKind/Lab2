package Pokemons;

import Moves.SpecialMoves.IcyWind;
import ru.ifmo.se.pokemon.*;

public class Piloswine extends Swinub{
    public Piloswine(String name, int level) {
        super(name, level);
        super.setType(Type.ICE, Type.GROUND);
        super.setStats(100, 100, 80, 60, 60, 50);
        addMove(new IcyWind());
        
    }
    public void anser() {
        System.err.println("Piloswine");
    }
    
}
