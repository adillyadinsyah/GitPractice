import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        LoginSystem system = new LoginSystem();
        Scanner sc = new Scanner(System.in);

        // Daftar user baru
        system.register("admin", "1234");
        system.register("yadin", "110");

        // Input login
        System.out.print("Masukkan username: ");
        String user = sc.nextLine();
        System.out.print("Masukkan password: ");
        String pass = sc.nextLine();

        // Proses login dan tampilkan daftar user
        if (system.login(user, pass)) {
            system.showAllUsers();
        }
    }
}
