import java.net.InetAddress;

public class Tugas1 {
    public static void main(String[] args) {
        try {
            InetAddress inet = InetAddress.getByName("www.google.com");

            System.out.println("Hostname : " + inet.getHostName());
            System.out.println("IP Address : " + inet.getHostAddress());
            System.out.println("Alamat Lengkap : " + inet.toString());

        } catch (Exception e) {
            System.out.println("Terjadi kesalahan: " + e.getMessage());
        }
    }
}
