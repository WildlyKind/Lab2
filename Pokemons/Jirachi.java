package Pokemons;

import Moves.SpecialMoves.ShadowBall;
import Moves.SpecialMoves.Thunderbolt;
import ru.ifmo.se.pokemon.*;
import Moves.SpecialMoves.*;
import Moves.StatusMoves.Swagger;



public class Jirachi extends Pokemon {
    public Jirachi(String name, int level) {
        super(name, level);
        super.setType(Type.STEEL, Type.PSYCHIC);
        super.setStats(100, 100, 100, 100, 100, 100);
        setMove(new Thunderbolt(), new Swagger(), new ShadowBall());
        
    }
}
