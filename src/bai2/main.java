package bai2;

import java.sql.SQLOutput;
import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Asset[] n = new Asset[100];
        int index = 0;

        while(true){
            System.out.println("""
                    1. nhập tài sản 
                    2. xuất báo cáo 
                    3. tìm kiếm sản phẩm 
                    4. sửa giá 
                    5. thoát
                    Lựa chọn: """);
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice){
                case 1:{
                    while(true){
                        System.out.println("""
                                1. nhập Computer
                                2. nhập NetworkDevice
                                3. Quay lại
                                Lựa chọn: """);
                        int choice2 = Integer.parseInt(sc.nextLine());

                        switch(choice2){
                            case 1:{
                                Computer c = new Computer();
                                System.out.print("Nhập assetCode: ");
                                c.setAssetCode(sc.nextLine());
                                System.out.print("Nhập name: ");
                                c.setName(sc.nextLine());
                                System.out.print("Nhập purchasePrice: ");
                                c.setPurchasePrice(Double.parseDouble(sc.nextLine()));
                                System.out.print("Nhập RAM: ");
                                c.setRam(sc.nextLine());
                                System.out.print("Nhập CPU: ");
                                c.setCpu(sc.nextLine());

                                n[index] = c;
                                index++;
                                System.out.println("✓ Đã thêm Computer thành công!\n");
                                break;
                            }
                            case 2:{
                                NetworkDevice h = new NetworkDevice();
                                System.out.print("Nhập assetCode: ");
                                h.setAssetCode(sc.nextLine());
                                System.out.print("Nhập name: ");
                                h.setName(sc.nextLine());
                                System.out.print("Nhập purchasePrice: ");
                                h.setPurchasePrice(Double.parseDouble(sc.nextLine()));
                                System.out.print("Nhập numberOfPorts: ");
                                h.setNumberOfPorts(sc.nextLine());

                                n[index] = h;
                                index++;
                                System.out.println("✓ Đã thêm NetworkDevice thành công!\n");
                                break;
                            }
                            case 3:{
                                System.out.println("Quay lại menu chính...\n");
                                break;
                            }
                            default:
                                System.out.println("Không có lựa chọn này!\n");
                        }

                        if(choice2 == 3) break;
                    }
                    break;
                }

                case 2:{
                    if(index == 0){
                        System.out.println("⚠ Chưa có tài sản nào!\n");
                        break;
                    }
                    System.out.println("\n========== DANH SÁCH TÀI SẢN ==========");
                    for(int i = 0; i < index; i++){
                        if(n[i] instanceof NetworkDevice){
                            System.out.println("\n----- NetworkDevice -----");
                        } else {
                            System.out.println("\n----- Computer -----");
                        }
                        n[i].show();
                    }
                    System.out.println("========================================\n");
                    break;
                }
                case 3 :{
                    while(true){
                        System.out.println("""
                                1. tìm kiêm mày tính 
                                2. tìm kiếm netWorkDivce
                                3 thoat""");
                        int choice3 = Integer.parseInt(sc.nextLine());
                        switch(choice3){
                            case 1: {
                                System.out.println("""
                                        1 tìm kiêm theo assetCode:
                                        2 tìm kiếm theo giá
                                        3 thoat""");

                                int choice4 = Integer.parseInt(sc.nextLine());
                                switch (choice4) {
                                    case 1: {
                                        System.out.print("nhâp ma assetCode muôn tim ");
                                        String ma = sc.nextLine();
                                        Computer tk = Computer.tkmaytinh(ma, n);
                                        if (tk != null) {
                                            System.out.println("=======================");
                                            System.out.println("kêt quả tim kiếm");
                                            tk.show();
                                            System.out.println("=======================");
                                        } else {
                                            System.out.println(" ko tim thấy kêt qua ");

                                        }
                                        break;
                                    }
                                    case 2: {
                                        System.out.println("nhập giá bạn muốn tim ");
                                        double gia = Double.parseDouble(sc.nextLine());
                                        Computer[] tkg = Computer.tkmaytinh(gia, n, index);
                                        if (tkg.length >= 0) {
                                            System.out.println("======================");
                                            System.out.println("kêt quả tim kiếm");
                                            for (int i = 0; i < tkg.length; i++) {
                                                tkg[i].show();
                                            }
                                            System.out.println("======================");

                                        } else {
                                            System.out.println("ko tim thấy ");
                                        }
                                        break;
                                    }
                                    case 3: {
                                        break;
                                    }

                                }
                                break;
                            }
                            case 2:{
                                System.out.println("""
                                        1 tìm kiêm theo assetCode:
                                        2 tìm kiếm theo giá
                                        3 thoat""");
                                int choice5 = Integer.parseInt(sc.nextLine());
                                switch (choice5) {
                                    case 1: {

                                    }
                                }

                                break;
                            }


                        }
                     break;
                    }

                }
                case 4:{
                    System.out.println("nhâp assetcosode bạn muôn sưat");
                    String ma = sc.nextLine();
                    for(int i = 0; i < index; i++){
                        if(n[i].getAssetCode().equals(ma)){
                            System.out.println("giá mới");
                            n[i].setPurchasePrice(Double.parseDouble(sc.nextLine()));
                        }
                    }
                    break;
                }

                case 5:{
                    System.out.println("Thoát chương trình. Tạm biệt!");
                    sc.close();
                    return;
                }

                default:
                    System.out.println("Không có lựa chọn này!\n");
            }
        }
    }
}