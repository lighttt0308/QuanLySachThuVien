package BTT9;

public class SACH {
    private String masach;
    protected String ngaynhap;
    protected Double donGia;
    protected int soLuong;
    protected String nxb;

    public SACH(String masach,String ngaynhap,Double donGia,int soLuong,String nxb){
        this.masach = masach;
        this.ngaynhap = ngaynhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nxb = nxb;
    }

    public void In(){
        System.out.println("Mã sách: "+masach);
        System.out.println("Ngày nhập: "+ngaynhap);
        System.out.println("Dơn giá: "+donGia);
        System.out.println("Số lượng: "+soLuong);
        System.out.println("Nhà xuất bản: " +nxb);
    }


}
