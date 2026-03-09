import java.io.IOException;

public class Bai4 {

    public static void main(String[] args) {

        try {
            System.out.println("Main: Đang gọi hàm processUserData()...");
            processUserData();

            System.out.println("Main: Lưu dữ liệu thành công! (Dòng này sẽ không được in ra nếu có lỗi)");
        } catch (IOException e) {
            System.out.println("\n[Lưới an toàn tại Main] Đã bắt được ngoại lệ!");
            System.out.println("Chi tiết lỗi: " + e.getMessage());
            System.out.println("Thực hiện ghi log và thông báo cho người dùng ứng dụng...");
        }

        System.out.println("\nChương trình vẫn tiếp tục chạy và kết thúc an toàn.");
    }

    public static void processUserData() throws IOException {
        System.out.println("  processUserData: Đang xử lý dữ liệu hợp lệ...");
        System.out.println("  processUserData: Đang gọi hàm saveToFile()...");

        saveToFile();

        System.out.println("  processUserData: Xử lý xong! (Sẽ bị bỏ qua nếu saveToFile có lỗi)");
    }

    public static void saveToFile() throws IOException {
        System.out.println("    saveToFile: Bắt đầu tiến trình ghi file vào ổ cứng...");

        boolean isDiskFull = true;

        if (isDiskFull) {
            System.out.println("    saveToFile: Rất tiếc, gặp sự cố môi trường!");
            throw new IOException("Ổ cứng đã đầy hoặc không có quyền ghi file!");
        }
    }
}