package Bai1;

public class AdminStaff extends Staff  implements ICapability{
    public double bonus;

    public double getBonus() {
        return bonus;
    }

    public void setBonus(double bonus) {
        this.bonus = bonus;
    }

    public AdminStaff() {
    }

    public AdminStaff(int id, String name, double baseSalary, double bonus) {
        super(id, name, baseSalary);
        this.bonus = bonus;
    }

    @Override
    public double calculateTotalSalary() {
        return baseSalary + bonus;
    }

    @Override
    public void checkPerformance() {
        if(calculateTotalSalary()>100000){
            System.out.println("hiệu suất cao");
        }
        else {
            System.out.println("hiệu xuất kém ");
        }
    }

    @Override
    public void showInfor() {
        super.showInfor();
        System.out.println("tổng lương"+calculateTotalSalary());
    }
}
