package model;

public class MenuItem implements Cookable {
    private String name;
    private double price;
    private String category;
    
    public MenuItem(String name, double price, String category) {
        setName(name);
        setPrice(price);
        setCategory(category);
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public double getPrice() {
        return price;
    }
    
    public String getCategory() {
        return category;
    }
    
    
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Menu item name cannot be empty");
        }
        if (name.length() < 3) {
            throw new IllegalArgumentException("Menu item name must be at least 3 characters");
        }
        this.name = name;
    }
    
    public void setPrice(double price) {
        if (price < 0) {
            throw new IllegalArgumentException("Price cannot be negative");
        }
        if (price == 0) {
            throw new IllegalArgumentException("Price cannot be zero");
        }
        this.price = price;
    }
    
    public void setCategory(String category) {
        if (category == null || category.trim().isEmpty()) {
            throw new IllegalArgumentException("Category cannot be empty");
        }
        this.category = category;
    }
    
    
    @Override
    public void cook() {
        System.out.println("🍳 Cooking " + name + "...");
        System.out.println("   Category: " + category);
        System.out.println("   Price: " + price + " KZT");
        System.out.println("✅ " + name + " is ready to serve!");
    }
    
    @Override
    public String getRecipe() {
        return "Recipe for " + name + " (" + category + ")";
    }
    
    
    public void displayInfo() {
        System.out.println("Item: " + name);
        System.out.println("Price: " + price + " KZT");
        System.out.println("Category: " + category);
    }
    
    @Override
    public String toString() {
        return name + " - " + price + " KZT (" + category + ")";
    }
}