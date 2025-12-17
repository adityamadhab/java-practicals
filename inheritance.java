class Parent {
    void display() {
        System.out.println("Parent class");
    }
}

class Child extends Parent {
    void displayChild() {
        System.out.println("Child class (Single Inheritance)");
    }
}

// Multilevel Inheritance
class GrandParent {
    void showGrandParent() {
        System.out.println("GrandParent class");
    }
}

class Parent2 extends GrandParent {
    void showParent() {
        System.out.println("Parent2 class");
    }
}

class Child2 extends Parent2 {
    void showChild() {
        System.out.println("Child2 class (Multilevel Inheritance)");
    }
}

// Hierarchical Inheritance
class Base {
    void showBase() {
        System.out.println("Base class");
    }
}

class Derived1 extends Base {
    void showDerived1() {
        System.out.println("Derived1 class (Hierarchical Inheritance)");
    }
}

class Derived2 extends Base {
    void showDerived2() {
        System.out.println("Derived2 class (Hierarchical Inheritance)");
    }
}

class Inheritance {
    public static void main(String[] args) {
        // Single Inheritance
        Child child = new Child();
        child.display();
        child.displayChild();

        // Multilevel Inheritance
        Child2 c2 = new Child2();
        c2.showGrandParent();
        c2.showParent();
        c2.showChild();

        // Hierarchical Inheritance
        Derived1 d1 = new Derived1();
        d1.showBase();
        d1.showDerived1();

        Derived2 d2 = new Derived2();
        d2.showBase();
        d2.showDerived2();
    }
}