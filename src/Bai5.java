class InvalidAgeException extends Exception {
    public InvalidAgeException(String msg) {
        super(msg);
    }
}

class User {
    private int age;

    public void setAge(int age) throws InvalidAgeException {
        if (age < 0) {
            throw new InvalidAgeException("Lỗi Nghiệp Vụ: Tuổi đăng ký không thể là số âm (" + age + ")!");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }
}

public class Bai5 {
    public static void main(String[] args) {
        User user = new User();

        try {
            user.setAge(25);
            System.out.println("Đăng ký thành công! Tuổi của user là: " + user.getAge());
        } catch (InvalidAgeException e) {
            System.out.println("Lỗi: " + e.getMessage());
        }

        try {
            user.setAge(-10);
            System.out.println("Tuổi đã được gán: " + user.getAge());

        } catch (InvalidAgeException e) {
            System.out.println(" Hệ thống đã chặn một dữ liệu sai");
            System.out.println("Chi tiết thông báo: " + e.getMessage());

            System.out.println("\n--- In ra Stack Trace để kiểm chứng ---");
            e.printStackTrace();
        }
    }
}