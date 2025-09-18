import java.io.*;
import java.net.*;

/////////////////////////////////////////////////////////////////////////
//
//  Class :         ChatClient
//  Description :   A simple chat client that connects to a server using
//                  TCP sockets. It allows bidirectional communication
//                  with the server and logs all received messages into
//                  a local file (ChatLog.txt).
//
//  Author :        Rutik Shivaji Thitame
//  Date :          18/09/2025
//
/////////////////////////////////////////////////////////////////////////


class ChatClient
{
    public static void main(String A[]) throws Exception
    {
        System.out.println("Marvellous Client is ready to connect with Server");

        Socket sobj = new Socket("localhost",5100);
        System.out.println("Marvellous client is succesfully connected with client");


        PrintStream pobj = new PrintStream(sobj.getOutputStream());

        BufferedReader bobj1 = new BufferedReader(new InputStreamReader(sobj.getInputStream()));

        BufferedReader bobj2 = new BufferedReader(new InputStreamReader(System.in));
        
        System.out.println("________________________________________________________");
        System.out.println("Marevellous chat messanger is ready to use");
        System.out.println("________________________________________________________");

        String str1 = null, str2 = null;
        String getBuffer;

        File fobj = new File("ChatLog.txt");

        if(!fobj.exists())
        {
            fobj.createNewFile();
        }

        BufferedWriter bWriter = new BufferedWriter(new FileWriter(fobj,true));

        while (!(str1 = bobj2.readLine()).equals("end")) 
        {
            pobj.println(str1);
            str2 = bobj1.readLine();
            getBuffer = "Server says : "+str2;
            bWriter.write(getBuffer.toCharArray(),0,getBuffer.length());
            bWriter.newLine();
            bWriter.flush();
            System.out.println("Server says : "+str2);
            System.out.println("Enter message for Server : ");
        }
    }
}
