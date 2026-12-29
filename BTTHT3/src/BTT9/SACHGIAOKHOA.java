package BTT9;

import java.util.Date;

public class SACHGIAOKHOA extends SACH {
    private String tinhTrang;

    public SACHGIAOKHOA(){}

    public SACHGIAOKHOA(String masach, Date ngaynhap, Double donGia, int soLuong, String nxb,int namxuatban,String tinhTrang){
        super(masach,ngaynhap,donGia,soLuong,nxb,namxuatban);
        this.tinhTrang=tinhTrang;
    }

    public void Nhap(){
        super.Nhap();
        System.out.println("Nhap tinh trang: ");
        tinhTrang=sc.nextLine();
    }

    public double ThanhTien(){
        if(tinhTrang.equalsIgnoreCase("Moi"))
            return donGia*soLuong;
        else
            return donGia*soLuong*0.5;
    }

    public String toString() {
        return super.toString()+ ",Tình trạng: "+tinhTrang + ",Thành tiền: "+ThanhTien();
    }
    public void In(){
        super.In();
        System.out.println("Tình trạng sách là: "+tinhTrang);
        System.out.println("Thành tiền là: "+ThanhTien());
    }

    public String getTinhTrang() {
        return tinhTrang;
    }
    public void setTinhTrang(String tt){
        this.tinhTrang=tt;
    }
}
