class Animal {
    String name = "Animal";

    Animal() {
        System.out.println("Animal Constructor.");
    }

    void sound() {
        System.out.println("Animal make Sound.");
    }
}

class Dog extends Animal {
    String name = "Dog";

    Dog() {
        super();
        System.out.println("Dog Constructor called.");
    }

    @Override
    void sound() {
        super.sound();
        System.out.println("Dog makes sound.");
    }

    void display() {
        System.out.println("Child name:" + name);
        System.out.println("Parent name:" + super.name);
    }
}

final class Cat {
    final void show() {
        System.out.println("This is final class.");
    }
}

public class SixProgram {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.sound();
        d.display();

        Animal a = new Dog();
        a.sound();

        Cat c = new Cat();
        c.show();
    }
}