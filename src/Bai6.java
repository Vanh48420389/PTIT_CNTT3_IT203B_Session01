import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

class InvalidAgeException1 extends Exception {
    public InvalidAgeException1(String msg) {
        super(msg);
    }
}

class User1 {
    private String name;
    private int age;

    public void setName(String name) {
        this.name = name;
    }

    // Cập nhật tên Exception ở chữ ký hàm
    public void setAge(int age) throws InvalidAgeException1 {
        if (age < 0) {
            // Cập nhật tên Exception khi ném ra
            throw new InvalidAgeException1("Tuổi đăng ký không thể là số âm (" + age + ")!");
        }
        this.age = age;
    }

    public void printUserName() {
        if (this.name != null && !this.name.trim().isEmpty()) {
            System.out.println("Tên người dùng: " + this.name.toUpperCase());
        } else {
            System.out.println("Cảnh báo: Người dùng chưa được thiết lập tên");
        }
    }
}

public class Bai6 {

    private static void logError(String errorType, Exception e) {
        String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        System.out.println("[ERROR] " + timestamp + " - [" + errorType + "] " + e.getMessage());
    }

    public static void main(String[] args) {
        // Cập nhật tên lớp khi khởi tạo đối tượng
        User1 user = new User1();

        user.printUserName();
        user.setName("Nguyễn Văn A");
        user.printUserName();

        String inputTuoi = "Hai mươi";
        int tuoiGiaLap = -5;

        try {
            int parsedAge = Integer.parseInt(inputTuoi);

            user.setAge(parsedAge);

            System.out.println("Gán tuổi thành công!");

        } catch (NumberFormatException e) {
            logError("NumberFormatException", e);

            // Cập nhật tên Exception trong khối catch
        } catch (InvalidAgeException1 e) {
            logError("InvalidAgeException1", e);

        }
    }
}