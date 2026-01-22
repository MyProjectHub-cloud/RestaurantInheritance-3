package model;

public class Chef extends Staff {
    private String specialization;
    
    public Chef(int staffId, String name, double salary, int experienceYears, String specialization) {
        super(staffId, name, salary, experienceYears);
        setSpecialization(specialization);
    }
    
    public String getSpecialization() {
        return specialization;
    }
    
    public void setSpecialization(String specialization) {
        if (specialization == null || specialization.trim().isEmpty()) {
            throw new IllegalArgumentException("Specialization cannot be empty");
        }
        this.specialization = specialization;
    }
    
    // MUST implement abstract method from Staff
    @Override
    public void work() {
        System.out.println("Chef " + name + " is cooking " + specialization + " dishes.");
    }
    
    // MUST implement abstract method from Staff
    @Override
    public String getRole() {
        return "Chef";
    }
    
    
    public void cookDish(String dishName) {
        System.out.println("Chef " + name + " is preparing: " + dishName);
    }
    
    
    public boolean isMasterChef() {
        return experienceYears >= 10;
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Role: Chef");
        System.out.println("Specialization: " + specialization);
        if (isMasterChef()) {
            System.out.println("⭐ MASTER CHEF");
        }
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Specialization: " + specialization;
    }
}