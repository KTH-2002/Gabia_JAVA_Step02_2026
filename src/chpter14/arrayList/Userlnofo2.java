import java.util.Scanner;

public class Userlnofo2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.print("아이디 입력(exit 입력시 종료): ");
            String id = sc.nextLine();

            if (id.equals("exit")) {
                System.out.println("프로그램 종료");
                break;
            }

            System.out.print("패스워드 입력: ");
            int pwd = sc.nextInt();
            sc.nextLine(); // 엔터 제거

            if (id.equals("smile") && pwd == 12345) {
                System.out.println("로그인 성공");
            } else {
                System.out.println("로그인 실패");
            }

            System.out.println("-------------------");
        }

        sc.close();
    }
}
