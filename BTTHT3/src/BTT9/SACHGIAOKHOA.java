package BTT9;

import java.util.Date;

public class SACHGIAOKHOA extends SACH {
    private String tinhTrang;

    public double ThanhTien(){
        if(tinhTrang.equalsIgnoreCase("Moi"))
            return donGia*soLuong;
        else
            return donGia*soLuong*0.5;
    }

    public SACHGIAOKHOA(String masach, String ngaynhap, Double donGia, int soLuong, String nxb,String tinhTrang){
        super(masach,ngaynhap,donGia,soLuong,nxb);
        this.tinhTrang=tinhTrang;
    }

    public String toString() {
        return super.toString()+ "Tình trạng: "+tinhTrang + "Thành tiền: "+ThanhTien();
    }
    public void In(){
        super.In();
        System.out.println("Tình trạng sách là: "+tinhTrang);
        System.out.println("Thành tiền là: "+ThanhTien());
    }
}
