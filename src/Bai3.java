public class Bai3 {
    public static class User {
        private int age;

        public void setAge(int age) {
            if (age < 0) {
                throw new IllegalArgumentException("Tuổi không thể âm!");
            }

            this.age = age;
        }

        public int getAge() {
            return age;
        }

        public static void main(String[] args) {
            User user = new User();

            user.setAge(25);
            System.out.println("Thành công! Tuổi của user là: " + user.getAge());

            try {
                user.setAge(-5);
                System.out.println("Tuổi đã được gán: " + user.getAge());
            } catch (IllegalArgumentException e) {
                System.out.println("Lỗi nghiệp vụ bị từ chối: " + e.getMessage());
            }
        }
    }
}
