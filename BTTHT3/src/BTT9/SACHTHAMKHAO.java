package BTT9;


public class SACHTHAMKHAO extends SACH {
    public double thue;

    public double ThanhTien(){
        return soLuong * donGia +thue;
    }

    public SACHTHAMKHAO(String masach, String ngaynhap, Double donGia, int soLuong, String nxb, Double thue){
        super(masach,ngaynhap,donGia,soLuong,nxb);
        this.thue=thue;
    }
    public void In() {
        super.In();
        System.out.println("Thuế: "+thue);
        System.out.println("Thành tiền là: " + ThanhTien());
    }

    public double TrungBinhDonGia(SACHTHAMKHAO[] ds, int n) {
        double tong = 0;
        for (int i = 0; i < n; i++) {
            tong =tong+ ds[i].donGia;
        }
        if (n == 0)
            return 0;
        return tong / n;
    }

    public String toString() {
        return super.toString() + "Thuế: " +thue +  "Thành tiền: "+ThanhTien();
    }


}
