package BTT9;
import java.util.ArrayList;
import java.io.FileWriter;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.BufferedReader;
import java.util.Date;

public class DSSACH {
    private ArrayList<SACH> ds = new ArrayList<>();

    // Them sach
    public void themSach(SACH s){
        s.Nhap();
        try{
            if(s.namxuatban<=0){
                throw new Exception("Nam xuat ban khong hop le");
            }
            if(s.soLuong<0){
                throw new Exception(("So luong khong hop le"));
            }
            if(s.donGia<0){
                throw new Exception("Don gia khong hop le");
            }
            if(timSach(s.masach)!=null){
                throw new Exception("Ma sach da ton tai");
            }
            ds.add(s);
            System.out.println("Them sach thanh cong!!!");
        }
        catch(Exception e){
            System.out.println("Loi: "+e.getMessage());
        }
    }

    //Tim sach
    public SACH timSach(String ma){
        for(SACH s: ds){
            if(s.masach.equalsIgnoreCase(ma)){
                return s;
            }
        }
        return null;
    }

    //Sua sach
    public void suaSach(String ma) {
        SACH s = timSach(ma);

        if (s != null) {
            String macu = s.masach;
            Date ngaynhapcu = s.ngaynhap;
            double dongiacu = s.donGia;
            int soluongcu = s.soLuong;
            String nxbcu = s.nxb;
            int namxuatbancu = s.namxuatban;

            String tinhtrangcu = null;
            double thuecu = 0;

            if (s instanceof SACHGIAOKHOA) {
                tinhtrangcu = ((SACHGIAOKHOA) s).getTinhTrang();
            }

            if (s instanceof SACHTHAMKHAO) {
                thuecu = ((SACHTHAMKHAO) s).getThue();
            }

            System.out.println("Vui long nhap lai thong tin sach: ");

            try {
                s.Nhap();

                if (s.namxuatban <= 0) {
                    throw new Exception("Nam xuat ban khong hop le");
                }
                if (s.soLuong < 0) {
                    throw new Exception("So luong khong hop le");
                }
                if (s.donGia < 0) {
                    throw new Exception("Don gia khong hop le");
                }
                if (timSach(s.masach) != s) {
                    throw new Exception("Ma sach da ton tai");
                }

                System.out.println("Sua sach thanh cong!!!");

            } catch (Exception e) {
                s.masach = macu;
                s.ngaynhap = ngaynhapcu;
                s.donGia = dongiacu;
                s.soLuong = soluongcu;
                s.nxb = nxbcu;
                s.namxuatban = namxuatbancu;

                if (s instanceof SACHGIAOKHOA) {
                    ((SACHGIAOKHOA) s).setTinhTrang(tinhtrangcu);
                }

                if (s instanceof SACHTHAMKHAO) {
                    ((SACHTHAMKHAO) s).setThue(thuecu);
                }

                System.out.println("Loi: " + e.getMessage());
            }
        } else {
            System.out.println("Khong tim thay sach!!!");
        }
    }

    //Hien thi danh sach
    public void hienThiDS(){
        if(ds.isEmpty()){
            System.out.println("Danh sach rong!");
        }
        else{
            for(SACH s:ds){
                System.out.println(s);
            }
        }
    }

    //Xoa Sach
    public void xoaSach(String ma){
        SACH s=timSach(ma);
        if(s!=null){
            ds.remove(s);
            System.out.println("Xoa sach thanh cong");
        }
        else{
            System.out.println("Khong tim thay sach");
        }
    }

    //Tong tien tat ca sach
    public double TONGTIEN(){
        double tong=0;
        for(SACH s:ds){
            tong+=s.ThanhTien();
        }
        return tong;
    }

    //Tong tien sach giao khoa
    public double TONGTIENSGK() {
        double tong = 0;
        for (SACH s : ds) {
            if(s instanceof SACHGIAOKHOA) {
                tong += s.ThanhTien();
            }
        }
        return tong;
    }

    //Tong tien sach tham khao
    public double TONGTIENSTK() {
        double tong = 0;
        for (SACH s : ds) {
            if(s instanceof SACHTHAMKHAO) {
                tong += s.ThanhTien();
            }
        }
        return tong;
    }

    //Tinh trung binh don gia sach tham khao
    public double TINHTRUNGBINHDONGIASTK(){
        double tong=0;
        int dem=0;
        for(SACH s:ds){
            if(s instanceof SACHTHAMKHAO){
                tong+=s.donGia;
                dem++;
            }
        }
        if(dem==0){
            System.out.println("Khong co sach tham khao!!!");
            return 0;
        }
        return tong/dem;
    }

    //Xuat sach giao khoa theo nha xuat ban
    public void XuatSGKTHEONHAXUATBAN(String nhaxuatban){
        boolean timThay=false;
        for(SACH s: ds){
            if(s instanceof SACHGIAOKHOA && s.nxb.equalsIgnoreCase(nhaxuatban)){
                s.In();
                timThay=true;
            }
        }
        if(timThay==false){
            System.out.println("Khong tim thay sach giao khoa cua nha xuat ban nay!!!");
        }
    }

    //Ghi File
    public void ghiFile(){
        try{
            BufferedWriter bw=new BufferedWriter(new FileWriter("SACH.TXT"));
            for(SACH s:ds) {
                String ngay = SACH.sdf.format(s.ngaynhap);
                if (s instanceof SACHGIAOKHOA) {
                    SACHGIAOKHOA sgk = (SACHGIAOKHOA) s;
                    bw.write("SGK|" + s.masach + "|" + ngay + "|" + s.donGia + "|" + s.soLuong
                            + "|" + s.nxb + "|" + s.namxuatban + "|" + sgk.getTinhTrang());
                } else if (s instanceof SACHTHAMKHAO) {
                    SACHTHAMKHAO stk = (SACHTHAMKHAO) s;
                    bw.write("STK|" + s.masach + "|" + ngay + "|" + s.donGia + "|" + s.soLuong
                            + "|" + s.nxb + "|" + s.namxuatban + "|" + stk.getThue());
                }
                bw.newLine();
            }
            bw.close();
            System.out.println("Ghi file thanh cong");
        }
        catch(Exception e){
            System.out.println("Loi ghi file: "+e.getMessage());
        }
    }

    public void docFile(){
        try{
            BufferedReader br=new BufferedReader(new FileReader("SACH.TXT"));
            ds.clear();
            String line;
            while((line=br.readLine()) !=null){
                try{
                    String[] a=line.split("\\|");
                    if(a.length<8){
                        throw new Exception("Du lieu trong file khong du");
                    }
                    String ma=a[1];
                    if(timSach(ma)!=null){
                        throw new Exception("Ma sach da ton tai");
                    }
                    Date ngay=SACH.sdf.parse(a[2]);
                    double gia=Double.parseDouble(a[3]);
                    int sl=Integer.parseInt(a[4]);
                    String nxb=a[5];
                    int nam=Integer.parseInt(a[6]);

                    if(nam<=0 || sl<0 || gia<0){
                        throw new Exception("Du lieu khong hop le");
                    }
                    if(a[0].equalsIgnoreCase("SGK")){
                        String tt=a[7];
                        SACHGIAOKHOA sgk=new SACHGIAOKHOA(ma,ngay,gia,sl,nxb,nam,tt);
                        ds.add(sgk);
                    }
                    else if(a[0].equalsIgnoreCase("STK")){
                        double thue=Double.parseDouble(a[7]);
                        if(thue<0){
                            throw new Exception("Thue khong hop le");
                        }
                        SACHTHAMKHAO stk=new SACHTHAMKHAO(ma,ngay,gia,sl,nxb,nam,thue);
                        ds.add(stk);
                    }
                    else{
                        throw new Exception("Loai sach khong hop le");
                    }
                }
                catch(Exception e){
                    System.out.println("Du lieu khong hop le: " +e.getMessage());
                }
            }
            br.close();
            System.out.println("Doc file thanh cong!!!");
        }
        catch(Exception e){
            System.out.println("Loi doc file: "+e.getMessage());
        }
    }
}

