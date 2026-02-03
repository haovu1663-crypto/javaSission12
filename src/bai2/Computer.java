package bai2;

public class Computer extends Asset{
    public String ram;
    public String cpu;
    public final static double khauhao = 1/5;

    public Computer(String assetCode, String name, double purchasePrice, String ram, String cpu) {
        super(assetCode, name, purchasePrice);
        this.ram = ram;
        this.cpu = cpu;
    }

    public Computer() {
    }

    public String getRam() {
        return ram;
    }

    public void setRam(String ram) {
        this.ram = ram;
    }

    public String getCpu() {
        return cpu;
    }

    public void setCpu(String cpu) {
        this.cpu = cpu;
    }

    @Override
    public double getMarketValue() {
    return purchasePrice+(purchasePrice*khauhao);
    }

    @Override
    public void show() {
        super.show();
        System.out.println("ram: "+ram);
        System.out.println("cpu: "+cpu);
        System.out.println("khấu hao là 20%");
        System.out.println("giá thi trường là "+getMarketValue());
    }
    public static Computer tkmaytinh (String as ,Asset[] mang ){
         for(int i=0;i<mang.length;i++){
             if(mang[i].getAssetCode().equals(as)){
                 return (Computer) mang[i];
             }
         }
        return null;
    }
    public static Computer[] tkmaytinh(double gia, Asset[] mang, int index) {
        // Đếm số lượng Computer thỏa mãn
        int count = 0;
        for(int i = 0; i < index; i++) {
            if(mang[i] instanceof Computer && mang[i].getPurchasePrice() >= gia) {
                count++;
            }
        }

        // Tạo mảng kết quả
        Computer[] result = new Computer[count];
        int j = 0;
        for(int i = 0; i < index; i++) {
            if(mang[i] instanceof Computer && mang[i].getPurchasePrice() >= gia) {
                result[j] = (Computer) mang[i];
                j++;
            }
        }

        return result;
    }

}
