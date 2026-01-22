package model;

public abstract class Staff {
    protected int staffId;
    protected String name;
    protected double salary;
    protected int experienceYears;
    
    public Staff(int staffId, String name, double salary, int experienceYears) {
        setStaffId(staffId);
        setName(name);
        setSalary(salary);
        setExperienceYears(experienceYears);
    }
    
    
    public int getStaffId() {
        return staffId;
    }
    
    public String getName() {
        return name;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public int getExperienceYears() {
        return experienceYears;
    }
    
    
    public void setStaffId(int staffId) {
        if (staffId <= 0) {
            throw new IllegalArgumentException("Staff ID must be positive");
        }
        this.staffId = staffId;
    }
    
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        if (name.length() < 2) {
            throw new IllegalArgumentException("Name must be at least 2 characters");
        }
        this.name = name;
    }
    
    public void setSalary(double salary) {
        if (salary < 0) {
            throw new IllegalArgumentException("Salary cannot be negative");
        }
        this.salary = salary;
    }
    
    public void setExperienceYears(int experienceYears) {
        if (experienceYears < 0) {
            throw new IllegalArgumentException("Experience years cannot be negative");
        }
        this.experienceYears = experienceYears;
    }
    
    
    public void displayInfo() {
        System.out.println("ID: " + staffId);
        System.out.println("Name: " + name);
        System.out.println("Salary: " + salary + " KZT");
        System.out.println("Experience: " + experienceYears + " years");
    }
    
    
    public boolean isExperienced() {
        return experienceYears >= 5;
    }
    
    
    public abstract void work();
    public abstract String getRole();
    
    @Override
    public String toString() {
        return "[" + getRole() + "] " + name + " (ID: " + staffId + ") - " + 
               salary + " KZT, " + experienceYears + " years exp";
    }
}