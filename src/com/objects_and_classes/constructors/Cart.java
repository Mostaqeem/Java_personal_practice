package com.objects_and_classes.constructors;

// Cart class demonstrating all concepts from video
class Cart {
    // ========== FIELDS (PROPERTIES) ==========
    private int cartId;
    private int userId;
    private Product[] products;
    private double totalNetPrice;
    private double totalGrossPrice;
    private double totalTax;

    // Static field
    private static int cartCounter = 0;

    // Fields of nested class types
    private Discount discount;
    private Tax tax;

    // ========== INITIALIZATION BLOCKS ==========
    // Non-static initialization block
    {
        // Executed before any constructor
        cartCounter++; // Increment counter for each cart
        products = new Product[0]; // Initialize empty array
        tax = new Tax(0.18); // Default tax rate 18%
        discount = new Discount(0.0, "NO_DISCOUNT"); // Default no discount
        System.out.println("Initialization block executed: Cart #" + cartCounter + " created");
    }

    // Static initialization block
    static {
        // Executed once when class is loaded
        System.out.println("Static initialization block executed: Cart class loaded");
    }

    // ========== CONSTRUCTORS ==========
    // Default constructor
    public Cart() {
        this.cartId = 0;
        this.userId = 0;
    }

    // Parameterized constructor
    public Cart(int cartId, int userId) {
        this.cartId = cartId;
        this.userId = userId;
    }

    // ========== METHODS (BEHAVIOR) ==========
    // Add product to cart
    public void addProduct(Product product) {
        if (product == null) {
            System.out.println("Cannot add null product!");
            return;
        }

        // Create new array with increased size
        Product[] newProducts = new Product[products.length + 1];

        // Copy existing products
        System.arraycopy(products, 0, newProducts, 0, products.length);

        // Add new product
        newProducts[products.length] = product;

        // Update products array
        products = newProducts;

        // Recalculate totals
        calculateTotals();
    }

    // Clear all products from cart
    public void clearCart() {
        products = new Product[0];
        calculateTotals();
    }

    // Private method to calculate totals
    private void calculateTotals() {
        totalNetPrice = 0;
        totalTax = 0;

        for (Product product : products) {
            totalNetPrice += product.getPrice();
            totalTax += product.getPrice() * product.getTaxRate();
        }

        totalGrossPrice = totalNetPrice + totalTax;

        // Apply discount if any
        if (discount != null && discount.getPercentage() > 0) {
            double discountAmount = totalGrossPrice * (discount.getPercentage() / 100);
            totalGrossPrice -= discountAmount;
        }
    }

    // ========== GETTERS AND SETTERS ==========
    public int getCartId() {
        return cartId;
    }

    public void setCartId(int cartId) {
        if (cartId >= 0) {
            this.cartId = cartId;
        } else {
            System.out.println("Cart ID cannot be negative!");
        }
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    // Return copy of products array for protection
    public Product[] getProducts() {
        Product[] copy = new Product[products.length];
        System.arraycopy(products, 0, copy, 0, products.length);
        return copy;
    }

    // No setter for products array to prevent direct modification

    public double getTotalNetPrice() {
        return totalNetPrice;
    }

    public double getTotalGrossPrice() {
        return totalGrossPrice;
    }

    public double getTotalTax() {
        return totalTax;
    }

    public Discount getDiscount() {
        return discount;
    }

    public void setDiscount(Discount discount) {
        this.discount = discount;
        calculateTotals(); // Recalculate with new discount
    }

    // Static getter for counter
    public static int getCartCounter() {
        return cartCounter;
    }

    // ========== toString METHOD ==========
    @Override
    public String toString() {
        return String.format(
                "Cart{cartId=%d, userId=%d, products=%d, totalNet=$%.2f, totalGross=$%.2f, totalTax=$%.2f, discount=%s}",
                cartId, userId, products.length, totalNetPrice, totalGrossPrice, totalTax,
                discount != null ? discount.getPercentage() + "%" : "None"
        );
    }

    // ========== NESTED CLASSES ==========
    // Static nested class
    public static class Discount {
        private double percentage;
        private String code;

        public Discount(double percentage, String code) {
            this.percentage = percentage;
            this.code = code;
        }

        public double getPercentage() {
            return percentage;
        }

        public void setPercentage(double percentage) {
            if (percentage >= 0 && percentage <= 100) {
                this.percentage = percentage;
            }
        }

        public String getCode() {
            return code;
        }

        public void setCode(String code) {
            this.code = code;
        }

        @Override
        public String toString() {
            return String.format("Discount{percentage=%.1f%%, code='%s'}", percentage, code);
        }
    }

    // Inner class (non-static)
    public class TaxCalculator {
        public double calculateTax(double amount, double taxRate) {
            return amount * taxRate;
        }

        public double calculateTaxForCurrentCart() {
            return totalTax; // Can access outer class fields
        }
    }

    // Another inner class
    private class Tax {
        private double rate;

        public Tax(double rate) {
            this.rate = rate;
        }

        public double getRate() {
            return rate;
        }

        public void setRate(double rate) {
            if (rate >= 0 && rate <= 1) {
                this.rate = rate;
            }
        }
    }
}