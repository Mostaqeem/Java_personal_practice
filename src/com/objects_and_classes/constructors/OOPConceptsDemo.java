package com.objects_and_classes.constructors;

// Main class to demonstrate all concepts
public class OOPConceptsDemo {
    public static void main(String[] args) {
        System.out.println("=== OOP Concepts Demo ===\n");

        // 1. Demonstrate Cart class with constructors
        System.out.println("1. Creating Cart objects with different constructors:");
        Cart cart1 = new Cart();
        System.out.println("Default constructor cart: " + cart1);

        Cart cart2 = new Cart(101, 1001);
        System.out.println("Parameterized constructor cart: " + cart2);

        // 2. Demonstrate adding products
        System.out.println("\n2. Adding products to cart:");
        Product product1 = new Product("Laptop", 999.99, 0.18);
        Product product2 = new Product("Mouse", 49.99, 0.18);
        Product product3 = new Product("Keyboard", 89.99, 0.18);

        cart1.addProduct(product1);
        cart1.addProduct(product2);
        cart1.addProduct(product3);

        System.out.println("After adding 3 products:");
        System.out.println(cart1);

        // 3. Demonstrate getters and setters
        System.out.println("\n3. Demonstrating getters and setters:");
        System.out.println("Cart ID before setter: " + cart1.getCartId());
        cart1.setCartId(999);
        System.out.println("Cart ID after setter: " + cart1.getCartId());

        // Try setting invalid cart ID
        System.out.println("\nTrying to set invalid cart ID (-5):");
        cart1.setCartId(-5);
        System.out.println("Cart ID remains: " + cart1.getCartId());

        // 4. Demonstrate product array protection
        System.out.println("\n4. Demonstrating array protection:");
        Product[] productsCopy = cart1.getProducts();
        System.out.println("Got products array copy, length: " + productsCopy.length);

        // Try to modify the copy (won't affect original)
        Product newProduct = new Product("Monitor", 299.99, 0.18);
        if (productsCopy.length > 0) {
            productsCopy[0] = newProduct; // Only modifies the copy
        }
        System.out.println("Original cart after modifying copy:");
        System.out.println(cart1);

        // 5. Demonstrate nested class usage
        System.out.println("\n5. Demonstrating nested classes:");

        // Using static nested class
        Cart.Discount discount = new Cart.Discount(15.0, "WELCOME15");
        System.out.println("Created discount: " + discount.getPercentage() + "% with code: " + discount.getCode());

        // Using inner class
        Cart cart3 = new Cart(303, 3003);
        Cart.TaxCalculator taxCalc = cart3.new TaxCalculator();
        System.out.println("\nCalculating tax for $100 with 18% rate:");
        double tax = taxCalc.calculateTax(100.0, 0.18);
        System.out.println("Tax amount: $" + tax);

        // 6. Show cart counter (static field)
        System.out.println("\n6. Total carts created: " + Cart.getCartCounter());

        // 7. Demonstrate invalid product addition
        System.out.println("\n7. Trying to add null product:");
        cart1.addProduct(null);
        System.out.println("Cart remains unchanged, product count: " + cart1.getProducts().length);

        // 8. Clear cart demonstration
        System.out.println("\n8. Clearing cart:");
        cart1.clearCart();
        System.out.println("After clearing: " + cart1);
    }
}



//// Demo class showing all concepts in action
//class ConceptExplainer {
//    public static void explainConcepts() {
//        System.out.println("\n=== CONCEPT EXPLANATIONS ===");
//        System.out.println("\n1. CLASS COMPONENTS:");
//        System.out.println("   - Fields: Properties that define object state");
//        System.out.println("   - Constructors: Special methods to initialize objects");
//        System.out.println("   - Methods: Behaviors that objects can perform");
//        System.out.println("   - Initialization Blocks: Code that runs before constructors");
//        System.out.println("   - Nested Classes: Classes within classes");
//
//        System.out.println("\n2. INITIALIZATION BLOCKS:");
//        System.out.println("   - Non-static: Runs before each constructor");
//        System.out.println("   - Static: Runs once when class is loaded");
//
//        System.out.println("\n3. GETTERS AND SETTERS:");
//        System.out.println("   - Getters: Access private fields safely");
//        System.out.println("   - Setters: Modify fields with validation");
//        System.out.println("   - Why use them: Encapsulation and control");
//
//        System.out.println("\n4. ARRAY PROTECTION:");
//        System.out.println("   - Return copies, not references");
//        System.out.println("   - Prevents external modification");
//
//        System.out.println("\n5. NESTED CLASSES:");
//        System.out.println("   - Static nested classes: Don't need outer instance");
//        System.out.println("   - Inner classes: Need outer instance, can access its fields");
//
//        System.out.println("\n6. KEY DIFFERENCES:");
//        System.out.println("   - Method vs Function: Methods are object behaviors");
//        System.out.println("   - Static vs Non-static: Class-level vs instance-level");
//        System.out.println("   - Constructor vs Method: Constructor initializes, method performs actions");
//    }
//}
//
//// Utility class to demonstrate method generation (like in Eclipse)
//class CodeGenerationDemo {
//    private String field1;
//    private int field2;
//    private boolean field3;
//
//    // These would be generated using IDE shortcuts:
//    // Alt + Shift + S → Generate Getters and Setters
//
//    public String getField1() {
//        return field1;
//    }
//
//    public void setField1(String field1) {
//        this.field1 = field1;
//    }
//
//    public int getField2() {
//        return field2;
//    }
//
//    public void setField2(int field2) {
//        this.field2 = field2;
//    }
//
//    public boolean isField3() {
//        return field3;
//    }
//
//    public void setField3(boolean field3) {
//        this.field3 = field3;
//    }
//
//    // Alt + Shift + S → Generate toString()
//    @Override
//    public String toString() {
//        return "CodeGenerationDemo [field1=" + field1 + ", field2=" + field2 + ", field3=" + field3 + "]";
//    }
//}