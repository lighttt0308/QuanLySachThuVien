
package BTT9;

import java.util.Scanner;

public class BTTH9 {
    public static void main(String[] args) {
        DSSACH ds=new DSSACH();
        Scanner sc= SACH.sc;
        int chon;
        do{
            System.out.println("\n==========QUAN LY SACH THU VIEN============");
            System.out.println("1.Them sach giao khoa");
            System.out.println("2.Them sach tham khao");
            System.out.println("3.Sua sach");
            System.out.println("4.Xoa sach");
            System.out.println("5.Tim sach");
            System.out.println("6.Hien thi danh sach");
            System.out.println("7.Tong tien tat ca sach");
            System.out.println("8.Tong tien sach giao khoa");
            System.out.println("9.Tong tien sach tham khao");
            System.out.println("10.Trung binh don gia sach tham khao");
            System.out.println("11.Xuat sach giao khoa theo nha xuat ban");
            System.out.println("12.Ghi file");
            System.out.println("13.Doc file");
            System.out.println("0.Thoat");
            System.out.print("Nhap lua chon: ");

            try{
                chon=Integer.parseInt(sc.nextLine());
                switch (chon){
                    case 1:
                        SACH sgk=new SACHGIAOKHOA();
                        ds.themSach(sgk);
                        break;

                    case 2:
                        SACH stk=new SACHTHAMKHAO();
                        ds.themSach(stk);
                        break;

                    case 3:
                        System.out.println("Nhap ma sach cua sach can sua: ");
                        String maSua=sc.nextLine();
                        ds.suaSach(maSua);
                        break;

                    case 4:
                        System.out.println("Nhap ma sach cua sach can xoa: ");
                        String maXoa=sc.nextLine();
                        ds.xoaSach(maXoa);
                        break;

                    case 5:
                        System.out.println("Nhap ma sach cua sach can tim: ");
                        String maTim=sc.nextLine();
                        SACH s=ds.timSach(maTim);
                        if(s!=null){
                            s.In();
                        }
                        else{
                            System.out.println("Khong tim thay sach can tim");
                        }
                        break;

                    case 6:
                        ds.hienThiDS();
                        break;

                    case 7:
                        System.out.println("Tong tien tat ca sach: "+ds.TONGTIEN());
                        break;

                    case 8:
                        System.out.println("Tong tien sach giao khoa: "+ds.TONGTIENSGK());
                        break;

                    case 9:
                        System.out.println("Tong tien sach tham khao: "+ds.TONGTIENSTK());
                        break;

                    case 10:
                        System.out.println("Trung binh don gia sach tham khao: "+ds.TINHTRUNGBINHDONGIASTK());
                        break;

                    case 11:
                        System.out.println("Nhap nha xuat ban: ");
                        String nxb=sc.nextLine();
                        ds.XuatSGKTHEONHAXUATBAN(nxb);
                        break;

                    case 12:
                        ds.ghiFile();
                        break;

                    case 13:
                        ds.docFile();
                        break;

                    case 0:
                        System.out.println("Thoat chuong trinh");
                        break;

                    default:
                        System.out.println("Lua chon khong hop le");
                }
            }catch(Exception e){
                System.out.println("Loi: "+e.getMessage());
                chon=-1;
            }
        }while(chon!=0);
    }
}
