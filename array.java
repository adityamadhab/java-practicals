class Array {
   public static void main(String[] args) {
        double[] myList = {1.2, 2.3, 3.4, 4.5};
        // Print all the array elements
        for (int i = 0; i < myList.length; i++) {
            System.out.println("Element at index " + i + ": " + myList[i]);
        }

        // Calculate the sum of all elements
        double sum = 0;
        for (int i = 0; i < myList.length; i++) {
            sum += myList[i];
        }
        System.out.println("Sum of all elements: " + sum);

        // Find the largest element
        double largest = myList[0];
        for (int i = 1; i < myList.length; i++) {
            if (myList[i] > largest) {
                largest = myList[i];
            }
        }
        System.out.println("Largest element: " + largest);  
   } 
}
