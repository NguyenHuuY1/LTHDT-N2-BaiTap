package chuong2.Phan1;

import java.util.Scanner;

public class bai4 {
    static class Student {
        Scanner sc = new Scanner(System.in);
        String hoTen;
        double diemToan, diemHoa,diemTB;

        // Conduction
        public Student(String hoTen, double diemToan, double diemHoa) {
            this.hoTen = hoTen;
            this.diemToan = diemToan;
            this.diemHoa = diemHoa;
        }
        //Tinh TB 2 mon
        double diemTB(){
            return (diemHoa+diemToan)/2;
        }

        // Nhap tham so
        void nhap() {
            System.out.println("Nhap Ho ten hoc sinh:");
            hoTen = sc.nextLine();
            System.out.println("Nhap diem Toan:");
            diemToan = sc.nextDouble();
            System.out.println("Nhap diem Hoa:");
            diemHoa = sc.nextDouble();
        }

        // Xuat ra man hinh
        void xuat() {
            System.out.println("Ho Ten: " + hoTen);
            System.out.println("Diem Toan: " + diemToan);
            System.out.println("Diem Hoa: " + diemHoa);
            System.out.println("Diem TB 2 mon:" + diemTB());
        }

        public static void main(String[] args) {
            Student hs = new Student(null, 0, 0);
            hs.nhap();
            hs.xuat();
        }
    }
}