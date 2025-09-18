import java.io.*;
import java.net.*;

/////////////////////////////////////////////////////////////////////////
//
//  Class :         ChatServer
//  Description :   A simple chat server that listens for a client
//                  connection on port 5100. It allows bidirectional
//                  communication with the client and logs all received
//                  messages into a local file (ChatLog.txt).
//
//  Author :        Rutik Shivaji Thitame
//  Date :          18/09/2025
//
/////////////////////////////////////////////////////////////////////////

class ChatServer
{
    public static void main(String A[]) throws Exception
    {
        ServerSocket ssobj = new ServerSocket(5100);
        System.out.println("Marvellous Server is waiting at port no.5100");
        Socket sobj = ssobj.accept();
        System.out.println("MArvellous Sever succesfully connected with Server");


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

        while ((str1 = bobj1.readLine()) != null) 
        {
            getBuffer = "Client says : "+str1;
            bWriter.write(getBuffer.toCharArray(),0,getBuffer.length());
            bWriter.newLine();
            bWriter.flush();
            System.out.println("Client says : "+str1);
            System.out.println("Enter the message for client : ");
            str2 = bobj2.readLine();
            pobj.println(str2);
        }
    }
}
