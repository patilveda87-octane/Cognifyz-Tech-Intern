import java.io.*;
import java.net.Socket;

public class ChatClient {
    
    public static void main(String[] args) {
        final String HOST = "localhost";
        final int PORT = 5000;

        try {

            Socket socket = new  Socket(HOST, PORT);

            BufferedReader keyboard = new BufferedReader(
                new InputStreamReader(System.in));

                BufferedReader serverInput = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

                    PrintWriter serverOutput = new PrintWriter(
                        socket.getOutputStream(),true);

                    System.out.print("Enter Your Name");
                    String name = keyboard.readLine();

                    Thread receive = new Thread(()->{

                        try  {
                            String message;

                            while ((message=serverInput.readLine())!=null) {
                                System.out.println(message);
                                
                            }
                        }catch(IOException ignored){

                        }
                    });
                    receive.start();
                    while (true) {
                        String message=keyboard.readLine();

                        serverOutput.println(name + ":"+message);

                        if(message.equalsIgnoreCase("exit")) {
                            break;
                        }
                        
                    }
                    socket.close();
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
