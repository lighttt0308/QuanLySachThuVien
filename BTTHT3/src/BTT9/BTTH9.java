
package BTT9;

public class BTTH9 {
    public static void main(String[] args) {

        // Tạo danh sách sách giáo khoa
        SACHGIAOKHOA[] ds1 = new SACHGIAOKHOA[3];

        ds1[0] = new SACHGIAOKHOA("01", "20/11/2026", 50000.0, 10, "Kim Đồng", "Moi");
        ds1[1] = new SACHGIAOKHOA("02", "21/11/2026", 30000.0, 20, "Giáo Dục", "Cu");
        ds1[2] = new SACHGIAOKHOA("03", "22/11/2026", 40000.0, 15, "Kim Đồng", "Moi");

        // Tạo danh sách sách tham khảo
        SACHTHAMKHAO[] ds = new SACHTHAMKHAO[3];

        ds[0] = new SACHTHAMKHAO("04", "20/11/2026", 20000.0, 10, "Kim Đồng", 1000.0);
        ds[1] = new SACHTHAMKHAO("05", "21/11/2026", 30000.0, 20, "Giáo Dục", 2000.0);
        ds[2] = new SACHTHAMKHAO("06", "22/11/2026", 40000.0, 15, "Trẻ", 3000.0);

        // Xuất danh sách sách giáo khoa
        double tongSGK = 0;

        for (int i = 0; i < 3; i++) {
            ds1[i].In();
            tongSGK += ds1[i].ThanhTien();
        }

        System.out.println("Tổng tiền sách giáo khoa: " + tongSGK);

        // Xuất danh sách sách tham khảo
        double tongSTK = 0;

        for (int i = 0; i < 3; i++) {
            ds[i].In();
            tongSTK += ds[i].ThanhTien();
        }

        System.out.println("Tổng tiền sách tham khảo: " + tongSTK);

        // Trung bình đơn giá sách tham khảo
        double tb = ds[0].TrungBinhDonGia(ds, 3);

        System.out.println("Trung bình đơn giá sách tham khảo: " + tb);

        // Xuất sách giáo khoa của nhà xuất bản X
        String x = "Kim Đồng";

        System.out.println("Sách giáo khoa của NXB " + x);

        for (int i = 0; i < 3; i++) {
            if (ds1[i].nxb.equalsIgnoreCase(x)) {
                ds1[i].In();
            }
        }
    }
}
