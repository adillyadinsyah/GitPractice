import java.util.ArrayList;

public class LoginSystem {
    private ArrayList<User> users = new ArrayList<>();

    public void register(String username, String password) {
        users.add(new User(username, password));
        System.out.println("User " + username + " berhasil didaftarkan!");
    }

    public boolean login(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.checkPassword(password)) {
                System.out.println("Login berhasil! Selamat datang, " + username);
                return true;
            }
        }
        System.out.println("Login gagal. Username atau password salah.");
        return false;
    }

    public void showAllUsers() {
        System.out.println("\nDaftar User Terdaftar:");
        for (User user : users) {
            System.out.println("- " + user.getUsername());
        }
    }
}
