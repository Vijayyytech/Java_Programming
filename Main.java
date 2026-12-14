abstract class Animal {
    abstract void sound();

    void eat() {
        System.out.println("Animal is eating");
    }
}

interface Pet {
    void play();
}

interface Friendly extends Pet {
    void greet();

    interface Care {
        void takeCare();
    }
}

class Dog extends Animal implements Friendly, Friendly.Care {

    public void sound() {
        System.out.println("Dog barks");
    }

    public void play() {
        System.out.println("Dog is playing");
    }

    public void greet() {
        System.out.println("Dog welcomes you");
    }

    public void takeCare() {
        System.out.println("Taking care of dog");
    }
}

public class Main {
    public static void main(String[] args) {
        Dog d = new Dog();

        d.sound();
        d.eat();
        d.play();
        d.greet();
        d.takeCare();
    }
}