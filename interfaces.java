interface Animal2 {
    void makeSound();
}

class Dog2 implements Animal2 {
    @Override
    public void makeSound() {
        System.out.println("Woof!");
    }
}

class Cat implements Animal2 {
    @Override
    public void makeSound() {
        System.out.println("Meow!");
    }
}

public class interfaces {
    public static void main(String[] args) {
        Animal2 dog = new Dog2();
        Animal2 cat = new Cat();

        dog.makeSound();
        cat.makeSound();
    }
}