package Bai1;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Staff [] nv = new Staff[100];
        int index = 0;
        while(true){
            System.out.println("""
                    1. thêm 
                    2. hiên thi 
                    3. sưa 
                    4.xoa
                    lựa chọn của bạn """);
            int choice = Integer.parseInt(sc.nextLine());
            switch(choice){
                case 1:{
                    System.out.println("""
                            1. tạo nhân viên Lecturer 
                            2. tao nhan viên adminStaff
                            lựa chon """);
                    int choice2 = Integer.parseInt(sc.nextLine());
                    switch(choice2){
                        case 1:{
                            Lecturer l = new Lecturer();
                            System.out.println("nhâp ID ");
                            l.setId(Integer.parseInt(sc.nextLine()));
                            System.out.println("nhâp tên ");
                            l.setName(sc.nextLine());
                            System.out.println("nhâp lương cơ bản ");
                            l.setBaseSalary(Float.parseFloat(sc.nextLine()));
                            System.out.println("nhâp số giờ day");
                            l.setTeachHours(Integer.parseInt(sc.nextLine()));
                            nv[index] = l;
                            index++;
                            break;

                        }
                        case 2:{
                            AdminStaff a = new AdminStaff();
                            System.out.println("nhâp ID ");
                            a.setId(Integer.parseInt(sc.nextLine()));
                            System.out.println("nhâp tên ");
                            a.setName(sc.nextLine());
                            System.out.println("nhâp lương cơ bản ");
                            a.setBaseSalary(Float.parseFloat(sc.nextLine()));
                            System.out.println("nhập tiên boun ");
                            a.setBonus(Float.parseFloat(sc.nextLine()));
                            nv[index] = a;
                            index++;
                            break;
                        }
                        default:{
                            System.out.println("ko có sự lựa chọn nay");
                        }

                    }
                 break;
                }
                case 2:{

                    for(int i = 0; i < index; i++){
                        if(nv[i] instanceof Lecturer){
                            System.out.println("_____ Lecturer _____");
                        }
                        else{
                            System.out.println("_____adimStaff _____");
                        }
                        nv[i].showInfor();
                    }
                    break;
                }
                case 3:{
                    System.out.println("nhập id nhân viên : ");
                    int id = Integer.parseInt(sc.nextLine());
                    for(int i = 0; i < index; i++){
                        if(nv[i].getId() == id){
                            System.out.println("name : ");
                            nv[i].setName(sc.nextLine());
                            System.out.println("base salary : ");
                            nv[i].setBaseSalary(Float.parseFloat(sc.nextLine()));
                            if(nv[i] instanceof Lecturer){
                                System.out.println("nhập số giờ dạy : "); // Thêm dòng này!
                                ((Lecturer) nv[i]).setTeachHours(Integer.parseInt(sc.nextLine()));
                            }
                            else{
                                System.out.println("nhập tiền bonus : "); // Thêm dòng này!
                                ((AdminStaff) nv[i]).setBonus(Float.parseFloat(sc.nextLine()));
                            }
                        }
                    }
                    break;
                    }
                    case 4:{
                        int dem = 0 ;
                        Staff[] nhap = new Staff[index];

                        System.out.println("nhập id nhân viên : ");

                        int id = Integer.parseInt(sc.nextLine());
                        for(int i = 0; i < index; i++){
                            if(nv[i].getId() != id){
                                nhap[dem] = nv[i];
                                dem++;
                            }
                        }
                        nv= nhap;
                    }



                }
            }

        }
    }

