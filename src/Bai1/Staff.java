package Bai1;

public abstract class Staff {
    public int id;
    public String name;
    public double baseSalary;

    public Staff(int id, String name, double baseSalary) {
        this.id = id;
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public Staff() {
    }
    public abstract double calculateTotalSalary();

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    public void setBaseSalary(double baseSalary) {
        this.baseSalary = baseSalary;
    }
    public void showInfor(){
        System.out.println("ID ="+id);
        System.out.println("NAME ="+name);
        System.out.println("BASE SALARY ="+baseSalary);

    }
}
