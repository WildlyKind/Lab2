import Pokemons.*;
import ru.ifmo.se.pokemon.*;

public class Main {  
    public static void main(String[] args) {    
        Battle b = new Battle();
        
        Swinub swinub = new Swinub("Картошка", 1); // объект swinub, представ экзмемп класса Swinub
        Jirachi jirachi = new Jirachi("Гномик", 1); // не определяет объект, а дает возможность на него ссылаться
        Mamoswine mamoswine = new Mamoswine("Зубастик", 40); // new динамически выделяет память для о и возвращ ссылку на него   
        
        Ekans ekans = new Ekans("Червячок", 1);
        Arbok arbor = new Arbok("Корбра", 23);
        Piloswine piloswine = new Piloswine("Моржик", 33);
        b.addAlly(swinub); 
        b.addAlly(jirachi);
        b.addAlly(mamoswine);   
        
        b.addFoe(ekans);
        b.addFoe(arbor);
        b.addFoe(piloswine);    
        b.go();

        //piloswine.anser();
        //mamoswine.anser();

    } 
}