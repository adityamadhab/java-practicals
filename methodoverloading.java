class methodoverloading {

    // Method with one int parameter
    void display(int a) {
        System.out.println("Displaying int: " + a);
    }

    // Method with two int parameters
    void display(int a, int b) {
        System.out.println("Displaying two ints: " + a + ", " + b);
    }

    public static void main(String[] args) {
        methodoverloading obj = new methodoverloading();
        obj.display(10);
        obj.display(10, 20);
    }
}