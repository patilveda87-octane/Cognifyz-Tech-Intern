import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {

    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.println("===================================");
        System.out.println("         CURRENCY CONVERTER        ");
        System.out.println("===================================");

        System.out.print("Enter base currency (example: USD): ");
        String baseCurrency = scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter target currency(example: INR): ");
        String targetCurrency =  scanner.nextLine().trim().toUpperCase();

        System.out.print("Enter amount: ");

        double amount;

        try {
            amount = Double.parseDouble(scanner.nextLine());

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount. Please enter a number.");
            scanner.close();
            return;
        }

        if (amount < 0) {
            System.out.println("Amount cannot be negative.");
            scanner.close();
            return;
            
        }
        try {
            String apiUrl = "https://open.er-api.com/v6/latest/USD" + baseCurrency;

            URL url = new URL(apiUrl);
            HttpURLConnection connection =
                  (HttpURLConnection) url.openConnection();


            connection.setRequestMethod("GET");
            connection.setConnectTimeout(10000);
            connection.setReadTimeout(10000);

            int responseCode = connection.getResponseCode();

            if (responseCode != HttpURLConnection.HTTP_OK) {
                System.out.println("Unable to get exchange rate.");
                System.out.println("HTTP Response Code: " + responseCode);
                scanner.close();
                return;
                
            }

            BufferedReader reader = new BufferedReader(
                new InputStreamReader(connection.getInputStream())
            );

            StringBuilder response = new StringBuilder();
            String line;

            while ((line = reader.readLine()) != null) {
                response.append(line);
                
            }

            reader.close();
            connection.disconnect();

            String jsonResponse = response.toString();

            String searchText = "\"" + targetCurrency + "\":";

            int currencyPosition = jsonResponse.indexOf(searchText);

            if (currencyPosition == -1) {
                System.out.println("Target currency was not found.");
                scanner.close();
                return;
                
            }
            int valueStart = currencyPosition + searchText.length();
            int valueEnd = valueStart;

            while (valueEnd < jsonResponse.length()) {

                char currentChar = jsonResponse.charAt(valueEnd);

                if (currentChar == ',' || currentChar == '}') {
                    break;
                    
                }

                valueEnd++;
                
            }

            String rateText = jsonResponse
                    .substring(valueStart, valueEnd)
                    .trim();

                    double exchangeRate = Double.parseDouble(rateText);

                    double convertedAmount = amount * exchangeRate;

                    System.out.println();
                    System.out.println("------------------------------------------------");
                    System.out.println("Conversion Result");
                    System.out.println("--------------------------------------------------");
                    System.out.printf("%.2f %s = %.2f %s%n",
                        amount,
                        baseCurrency,
                        convertedAmount,
                        targetCurrency);
                    
                        System.out.printf("Exchange Rate: 1 %s = %.4f %s%n",
                            baseCurrency,
                            exchangeRate,
                            targetCurrency);

                        System.out.println("-----------------------------------------------");

        } catch (Exception e) {
            System.out.println("Something went wrong while connecting to the API");
            System.out.println("please check your  internet connection and try again");
        }
          
        scanner.close();

        } 
    }
    

