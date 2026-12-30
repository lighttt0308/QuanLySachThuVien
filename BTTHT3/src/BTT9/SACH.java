package BTT9;
import java.util.Scanner;
import java.util.Date;
import java.text.SimpleDateFormat;

public abstract class SACH implements IThanhtien {
    protected String masach;
    protected Date ngaynhap;
    protected double donGia;
    protected int soLuong;
    protected String nxb;
    protected int namxuatban;
    protected static SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
    protected static Scanner sc=new Scanner(System.in);

    public String getMasach() {
        return masach;
    }
    public void setMasach(String ms){
        this.masach=ms;
    }
    public Date getNgaynhap(){
        return ngaynhap;
    }
    public void setNgaynhap(Date ngaynhap){
        this.ngaynhap=ngaynhap;
    }
    public double getDonGia(){
        return donGia;
    }
    public void setDonGia(double donGia){
        this.donGia=donGia;
    }
    public int getSoLuong(){
        return soLuong;
    }
    public void setSoLuong(int sl){
        this.soLuong=sl;
    }
    public String getNxb(){
        return nxb;
    }
    public void setNxb(String nhaxuatban){
        this.nxb=nhaxuatban;
    }
    public int getNamxuatban(){
        return namxuatban;
    }
    public void setNamxuatban(int namxuatban){
        this.namxuatban=namxuatban;
    }

    public SACH(){}

    public SACH(String masach,Date ngaynhap,Double donGia,int soLuong,String nxb,int namxuatban){
        this.masach = masach;
        this.ngaynhap = ngaynhap;
        this.donGia = donGia;
        this.soLuong = soLuong;
        this.nxb = nxb;
        this.namxuatban=namxuatban;
    }

    public void Nhap(){
        System.out.println("Nhap ma sach: ");
        masach=sc.nextLine();
        do{
            try{
                System.out.println("Nhap ngay nhap(dd/MM/yyyy): ");
                ngaynhap=sdf.parse(sc.nextLine());
            }
            catch(Exception e){
                ngaynhap=null;
                System.out.println("Ngay nhap khong hop le");
            }
        }while(ngaynhap==null);
        System.out.println("Nhap don gia sach: ");
        donGia=Double.parseDouble(sc.nextLine());
        System.out.println("Nhap so luong sach: ");
        soLuong=Integer.parseInt(sc.nextLine());
        System.out.println("Nhap nha xuat ban sach: ");
        nxb=sc.nextLine();
        System.out.println("Nhap nam xuat ban sach: ");
        namxuatban=Integer.parseInt(sc.nextLine());
    }
    @Override
    public String toString() {
        String ngay="";
        if(ngaynhap!=null){
            ngay=sdf.format(ngaynhap);
        }
        return "Mã sách: " +masach + ",Ngày nhập: "+ngay + ",Đơn giá: "+donGia + ",Số lượng: " +soLuong + ",Nhà xuất bản: " +nxb + ",Nam xuat ban: "+namxuatban;
    }

    public abstract double ThanhTien();

    public void In(){
        System.out.println("Mã sách: "+masach);
        if(ngaynhap!=null){
            System.out.println("Ngày nhập: "+sdf.format(ngaynhap));
        }
        System.out.println("Dơn giá: "+donGia);
        System.out.println("Số lượng: "+soLuong);
        System.out.println("Nhà xuất bản: " +nxb);
        System.out.println(("Nam xuat ban: "+namxuatban));
    }


}
