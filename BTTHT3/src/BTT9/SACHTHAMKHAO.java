package BTT9;

import java.util.Date;

public class SACHTHAMKHAO extends SACH {
    private double thue;

    public SACHTHAMKHAO(){}

    public SACHTHAMKHAO(String masach, Date ngaynhap, Double donGia, int soLuong, String nxb,int namxuatban, Double thue){
        super(masach,ngaynhap,donGia,soLuong,nxb,namxuatban);
        this.thue=thue;
    }

    public void Nhap(){
        super.Nhap();
        do{
            try {
                System.out.println("Nhap thue: ");
                thue = Double.parseDouble(sc.nextLine());
                if(thue<0){
                    throw new Exception(("Thue khong duoc am"));
                }
            }catch(Exception e){
                thue=-1;
                System.out.println("Thue khong hop le vui long nhap lai");
            }
        }while(thue<0);
    }

    public void In() {
        super.In();
        System.out.println("Thuế: "+thue);
        System.out.println("Thành tiền là: " + ThanhTien());
    }

    public double ThanhTien(){
        return soLuong * donGia +thue;
    }

    public String toString() {
        return super.toString() + ",Thuế: " +thue +  ",Thành tiền: "+ThanhTien();
    }

    public double getThue() {
        return thue;
    }
    public void setThue(double thue){
        this.thue=thue;
    }
}
