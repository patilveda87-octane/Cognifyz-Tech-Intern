 import java.io.IOException;
 import java.net.ServerSocket;
 import java.net.Socket;
 import java.util.ArrayList;

 public class ChatServer {
 
    static ArrayList<ClientHandler> clients = new ArrayList<>();

    public static void main(String[] args) {
        final int PORT = 5000;
        
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);

            System.out.println("=================================================");
            System.out.println("Multi-Client Chat Server Started");
            System.out.println("Port : "+PORT);
            System.out.println("Waiting for clients....");
            System.out.println("==================================================");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("New Client Connected.");

                ClientHandler client = new ClientHandler(socket);

                clients.add(client);

                Thread thread = new Thread(client);
                thread.start();
                
                
            }

        }catch(IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void broadcast(String message, ClientHandler sender) {

        for (ClientHandler client: clients) {

            

                if (client != sender) {
                    client.sendMessage(message);

                    
                }
            }
        }

        public static void removeClient(ClientHandler client){
            clients.remove(client);
            System.out.println("Client Disconnected");
        }
        
    }
    
 
