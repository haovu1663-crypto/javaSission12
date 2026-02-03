package Bai1;

public class Lecturer extends Staff  implements ICapability {
    public int TeachHours;

    public Lecturer(int id, String name, double baseSalary, int teachHours) {
        super(id, name, baseSalary);
        TeachHours = teachHours;
    }


    public Lecturer() {
    }

    @Override
    public void checkPerformance() {
        if(TeachHours>10){
            System.out.println("hiệu xuất rất tôt");
        }
        else {
            System.out.println("hiệu xuất kém ");
        }
    }

    public double calculateTotalSalary() {
        return baseSalary +( TeachHours *200000);
    }

    public int getTeachHours() {
        return TeachHours;
    }

    public void setTeachHours(int teachHours) {
        TeachHours = teachHours;
    }

    @Override
    public void showInfor() {
        super.showInfor();
        System.out.println("Teach Hours :"+TeachHours);
        System.out.println("tổng lương = "+calculateTotalSalary());
    }
}
