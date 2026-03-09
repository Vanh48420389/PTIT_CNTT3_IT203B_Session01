import java.util.Scanner;

public class Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vui long nhap tong so nguoi :");
        int human = sc.nextInt();
        System.out.println("Vui long nhap so nhom :");
        int group = sc.nextInt();
        try {
            int peopleInGroup = human/group;
            System.out.println("So nguoi trong 1 nhom la :" + peopleInGroup);
        }catch (NumberFormatException e){
            System.out.println("Loi khong chia duoc cho khong");
        }finally {
            sc.close();
        }
    }
}
