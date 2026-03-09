import java.io.FileNotFoundException;
import java.util.Scanner;

class InvalidAgeException2 extends Exception {
    public InvalidAgeException2(String message) {
        super(message);
    }
}

class InvalidEmailException extends Exception {
    public InvalidEmailException(String message) {
        super(message);
    }
}

public class ThucHanhss1 {

    public static String registerUser(String name, String ageInput, String email)
            throws InvalidAgeException2, InvalidEmailException {

        int age = Integer.parseInt(ageInput);

        if (age < 18) {
            throw new InvalidAgeException2("Lỗi nghiệp vụ: Tuổi không đủ để đăng ký hệ thống.");
        }

        if (!email.contains("@")) {
            throw new InvalidEmailException("Lỗi nghiệp vụ: Email không hợp lệ (thiếu ký tự @).");
        }

        return "Tên: " + name + " | Tuổi: " + age + " | Email: " + email;
    }

    public static void saveUserToFile(String userData) throws FileNotFoundException {
        System.out.println("Hệ thống đang tiến hành lưu dữ liệu: " + userData);

        boolean isFileMissing = true;
        if (isFileMissing) {
            throw new FileNotFoundException("Lỗi hệ thống: Không tìm thấy file lưu trữ.");
        }

        System.out.println("Lưu file thành công!");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("--- CHƯƠNG TRÌNH ĐĂNG KÝ NGƯỜI DÙNG ---");

        try {
            System.out.print("Vui lòng nhập Tên: ");
            String name = scanner.nextLine();

            System.out.print("Vui lòng nhập Tuổi: ");
            String ageInput = scanner.nextLine();

            System.out.print("Vui lòng nhập Email: ");
            String email = scanner.nextLine();

            String userData = registerUser(name, ageInput, email);
            System.out.println(" Đăng ký thành công thông tin hợp lệ");

            saveUserToFile(userData);

        } catch (NumberFormatException e) {
            System.out.println("Lỗi đầu vào: Tuổi phải là một con số");

        } catch (InvalidAgeException2 e) {
            System.out.println(e.getMessage());

        } catch (InvalidEmailException e) {
            System.out.println(e.getMessage());

        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());

        } finally {
            if (scanner != null) {
                scanner.close();
            }
        }
    }
}