package BTT9;

public abstract class SACH implements IThanhtien {
    protected String masach;
    protected String ngaynhap;
    protected Double donGia;
    protected int soLuong;
    protected String nxb;
    public void setMasach(String masach){
        this.masach=masach;
    }
    public String getMasach(){
        return masach;
    }
    public SACH(String masach,String ngaynhap,Double donGia,int soLuong,String nxb){
        this.masach = masach;
        this.ngaynhap = ngaynhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nxb = nxb;
    }

    @Override
    public String toString() {
        return "Mã sách: " +masach + ",Ngày nhập: "+ngaynhap + ",Đơn giá: "+donGia + ",Số lượng: " +soLuong + ",Nhà xuất bản: " +nxb;
    }

    public double ThanhTien(){
        return soLuong*donGia;
    }

    public void In(){
        System.out.println("Mã sách: "+masach);
        System.out.println("Ngày nhập: "+ngaynhap);
        System.out.println("Dơn giá: "+donGia);
        System.out.println("Số lượng: "+soLuong);
        System.out.println("Nhà xuất bản: " +nxb);
    }


}
