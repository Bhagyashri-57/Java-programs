
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.util.Scanner;

public class UDPServer {
    public static void main(String[] args) throws
    java.lang.Exception{

        DatagramSocket ds = new DatagramSocket(1234);
        Scanner sc = new Scanner(System.in);

        InetAddress ip = InetAddress.getByName("localhost");

        System.out.println("Server is Waiting...");
        System.out.println("Enter the message to send to Client");
        System.out.println("Type exit to stop");

        while (true) {

            System.out.print("Server: ");
            String msg = sc.nextLine();

            byte[] data = msg.getBytes();

            DatagramPacket dp = new DatagramPacket(
                data, data.length, ip, 1235
            );

            ds.send(dp);

            if (msg.equalsIgnoreCase("exit")) {
                break;
            }
        }

        ds.close();
        sc.close();
    }
}
