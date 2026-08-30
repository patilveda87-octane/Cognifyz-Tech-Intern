import java.io.*;
import java.net.Socket;

public class ClientHandler implements Runnable {

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;

    public ClientHandler(Socket socket) {

        this.socket=socket;

        try {

            input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));
            
            output = new PrintWriter(
                socket.getOutputStream(), true);

            }catch(IOException e) {
                e.printStackTrace();
            } 
    }
    public void sendMessage(String message) {
        output.println(message);
    
    }
    @Override
    public void run() {

        try {

            String message;

            while ((message = input.readLine()) != null) {

                if (message.toLowerCase().endsWith(":exit")) {
                    break;

                    
                }
                System.out.println(message);

                ChatServer.broadcast(message,this);

                
            }
        }catch(IOException e) {

            System.out.println("Connection closed.");
        
        }finally {
            ChatServer.removeClient(this);

            try{
                socket.close();


            }catch (IOException ignored) {

            }
        }
        }
    }
        
    


               
            
        