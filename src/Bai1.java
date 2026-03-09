import java.util.Scanner;

public class Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int year =0;
        try {
            System.out.println("Vui long nhap nam sinh cua ban :");
            String input = sc.nextLine();
            year = Integer.parseInt(input);
            int age = 2026 - year;
            System.out.println("Tuoi cua ban la : " + age);
        }catch (NumberFormatException e){
            System.out.println("Loi");
        }finally {
            sc.close();
        }
    }
}
