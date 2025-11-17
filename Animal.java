public class Animal {
    void makeSound() {}
}

// Наследники
class Cat extends Animal {
    void makeSound() {
        System.out.println("Мяу!");
    }
}

class Dog extends Animal {
    void makeSound() {
        System.out.println("Гав-гав!");
    }
}

class Anser {
    public static void main(String[] args) {
        Animal cat = new Cat();
        Animal dog = new Dog();

        cat.makeSound();
        dog.makeSound();
    }
}

/*Единообразная обработка с помощью
общего интерфейса различных типов
данных.
● Виды полиморфизма:
– ad hoc (специальный) - перегрузка
– подтипов
– параметрический */