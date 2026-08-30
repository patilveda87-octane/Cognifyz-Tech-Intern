import java.io.*;
import java.util.Scanner;

public class FileEncryptionDecryption {

    static final int SHIFT = 3;

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("=================================================");
        System.out.println("             FILE ENCRYPTION / DECRYPTION");
        System.out.println("==================================================");

        System.out.println("1.Encrypt File");
        System.out.println("2.Decrypt File");

        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter input file path or file name: ");
        String inputFile = sc.nextLine();

        System.out.print("Enter output file name: ");
        String outputFile = sc.nextLine();

        try {

            BufferedReader reader = new BufferedReader(new FileReader(inputFile));
            BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile));

            String line;

            while ((line = reader.readLine()) != null) {
                String result = "";

                if (choice == 1) {
                    result = encrypt(line);
                } else if (choice == 2) {
                    result = decrypt(line);
                    
                }
                else{
                    System.out.println("Invalid Choice!");
                    reader.close();
                    writer.close();
                    sc.close();
                    return;
                }

                writer.write(result);
                writer.newLine();
                    
                }

                reader.close();
                writer.close();

                System.out.println("\nOperation completed successfully!");
                System.out.println("Output saved as: " + outputFile);


                
            }catch(FileNotFoundException e) {
                System.out.println("Input file not found.");
            } catch(IOException e) {
                System.out.println("Error while processing the file.");

            }
            sc.close();
    
        }
        public static String encrypt(String text) {

            StringBuilder encrypted = new StringBuilder();

            for(char ch : text.toCharArray()) {
                encrypted.append((char) (ch + SHIFT));

            }
            return encrypted.toString();

            
        }
        public static String decrypt(String text) {
            StringBuilder decryped = new StringBuilder();

            for(char ch: text.toCharArray()) {
                decryped.append((char)(ch - SHIFT));
            }
            return decryped.toString();
        }
    }

    

