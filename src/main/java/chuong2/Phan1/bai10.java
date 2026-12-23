package chuong2.Phan1;

public class bai10 {
    static class SinhVien {
        private String maSinhVien, hoTen;
        private int tuoi;
        private double diemTB;

        public SinhVien() {
        }

        public SinhVien(String maSinhVien, String hoTen, int tuoi, double diemTB) {
            this.maSinhVien=maSinhVien;
            this.hoTen=hoTen;
            setTuoi(tuoi);
            setDiemTB(diemTB);
        }

        public String getMaSinhVien() {
            return maSinhVien;
        }

        public void setMaSinhVien(String maSinhVien) {
            this.maSinhVien = maSinhVien;
        }

        public String getHoTen() {
            return hoTen;
        }

        public void setHoTen(String hoTen) {
            this.hoTen = hoTen;
        }

        public int getTuoi(int tuoi) {
            return tuoi;
        }

        public void setTuoi(int tuoi) {
            if (18 < tuoi || 100 > tuoi) {
                this.tuoi=tuoi;
            } else {
                System.out.println("So tuoi cua ban khong hop le!!!!");
            }
        }

        public double getDiemTB() {
            return diemTB;
        }

        public void setDiemTB(double diemTB) {
            if (0>=diemTB || diemTB<=10 ) {
                this.diemTB=diemTB;
            }else{
                System.out.println("Diem khong hop le!!!!");
            }
        }
        private String xepLoaiHocLuc(double diemTB){
            if (diemTB>=8.5) {
                return "Gioi";
            }else if(diemTB>=6.5){
                return "Kha";
            }else if(diemTB>=5){
                return "Trung Binh";
            }else{
                return "Yeu";
            }
        }
        void htTT(){
            System.out.println("_________________________");
            System.out.println("Ma Sinh Vien:"+getMaSinhVien());
            System.out.println("Ho ten: "+getHoTen());
            System.out.println("Tuoi: "+getTuoi(tuoi));
            System.out.println("Diem Trung Binh: "+getDiemTB());
            System.out.println("Xep Loai: "+xepLoaiHocLuc(diemTB));
        }

        public int getTuoi() {
            return tuoi;
        }
        public static void main(String[] args) {
            SinhVien sv1 = new SinhVien();
            sv1.setMaSinhVien("CD26CT8");
            sv1.setHoTen("Nguyen Huu Y");
            sv1.setTuoi(20);
            sv1.setDiemTB(8);
            sv1.htTT();
        }
    }
}
