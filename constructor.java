class Constructor {
    int number;
    String text;

    // Default constructor
    Constructor() {
        this.number = 0;
        this.text = "Default";
    }

    // Parameterized constructor
    Constructor(int number, String text) {
        this.number = number;
        this.text = text;
    }

    void display() {
        System.out.println("Number: " + number + ", Text: " + text);
    }

    public static void main(String[] args) {
        Constructor obj1 = new Constructor();
        Constructor obj2 = new Constructor(42, "Hello");

        obj1.display();
        obj2.display();
    }
}