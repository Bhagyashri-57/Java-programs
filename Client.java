import java.net.DatagramPacket;
import java.net.DatagramSocket;
public class Client {
    public static void main(String[] args) throws 
    java.lang.Exception{
        DatagramSocket ds=new DatagramSocket(1235);
        System.out.println("Client is waiting for the messages...");
        while (true) { 
            byte[]data=new byte[1024];
            DatagramPacket dp=new DatagramPacket(data,data.length);
            ds.receive(dp);
            String msg=new String(dp.getData(),0,dp.getLength());
            System.out.println("Message from Server: "+msg);
            if(msg.equalsIgnoreCase("Exit")){
                break;
        }}

        ds.close();
    }
}
