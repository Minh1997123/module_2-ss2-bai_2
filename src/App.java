import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        System.out.print("moi nhap so thang : ");
        int month = Integer.parseInt(scanner.nextLine());

        switch (month) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                System.out.printf("thang %d co 31 ngay", month);
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                System.out.printf("thang %d co 30 ngay", month);
                break;
            case 2:
                System.out.print("thang co 28 hoac 29 ngay");
                break;
            default:
                System.out.print("thang khong hop le");
        }

    }
}
