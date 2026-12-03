import java.util.Scanner;
public class CRC {
    static String divisor="10001000000100001";
    static String divide(String data){
    char[] bits=data.toCharArray();
    for(int i=0;i<=bits.length-divisor.length();i++){
        if(bits[i]=='1'){
            for(int j=0;j<=divisor.length();j++){
                bits[i+j]=(bits[i+j]==divisor.charAt(j)) ? '0':'1';
            }

        }
    }
    return new String(bits,bits.length-16,16);
}
public static void main(String[]args){
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the Binary Data:");
    String data=sc.nextLine();
    if(!data.matches("[01]+")){
        System.out.println("Invalid Binary data ");
    }
    String appendData=data +"0000000000000000";
    String crc=divide(appendData);
    String codeword=data+crc;
    System.out.println("CRC: "+crc);
    System.out.println("Transmitted Codeword: "+codeword);
    System.out.println("Enter the received codeword: ");
    String received=sc.nextLine();
    if(!received.matches("[01]+")|| received.length()!=codeword.length()){
        System.out.println("Invalid Received codeword!");
        return;

    }
    String remainder=divide(received);
    if(remainder.equals("00000000000000000"))
        System.out.println("No error detected");
    else
        System.out.println("Error Detected");

}
}

