import java.util.Scanner;

public class PasswordStrengthChecker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("==================================================================");
        System.out.println("       PASSWORD STRENGTH CHECKER            ");
        System.out.println("===================================================================");

        System.out.print("Enter your password: ");
        String password = sc.nextLine();

        checkPassword(password);

        sc.close();
    }

    public static void checkPassword(String password){
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;
        boolean hasSpecial = false;

        int score = 0;

        for(int i=0;i<password.length();i++){

            char ch = password.charAt(i);

            if (Character.isUpperCase(ch))
                hasUpper = true;
            else if (Character.isLowerCase(ch)) 
                hasLower = true;

            else if (Character.isDigit(ch))
                hasDigit = true;

            else if (!Character.isLetterOrDigit(ch)) 
                hasSpecial = true;

                
            }

            if(password.length()>=8)
                score++;

            if(password.length()>=12)
                score++;

            if (hasUpper) 
                score++;
            if (hasLower) 
                score++;
            if (hasDigit) 
                score++;
            if (hasSpecial) 
                score++;
            

        System.out.println("\n=============================PASSWORD REPORT========================================");
        System.out.println("Password Length      :" + password.length());
        System.out.println("Contains Uppercase      :"+ hasUpper);
        System.out.println("Contains Lowecase    :" +hasLower);
        System.out.println("Contains Number      :" + hasDigit);
        System.out.println("Contains Special Characters    :" + hasSpecial);       
        
        System.out.println("---------------------------------");

        if (score>=6) 
            System.out.println("Password Strength : VERY STRONG");

        else if (score>=5)
            System.out.println("Password Strength : STRONG");

        else if (score>=4) 
        System.out.println("Password Strength : MEDIUM");
    
        else
            System.out.println("Password Strength : WEAK");
        
        System.out.println("\nSuggestions to Improve");
        
        if(password.length()<8)
            System.out.println("- Use at least 8 characters.");

        if (!hasUpper) 
            System.out.println("- Add at least one uppercase letter.");

        if(!hasLower)  
            System.out.println("- Add at least one lowercase letter.");
        
        if(!hasDigit)
            System.out.println("- Add at least one  number.");

        if(!hasSpecial)
            System.out.println("- Add at least one special character (@,#,$,%,&,etc)");

        if(password.length()>=8 && hasUpper && hasLower && hasDigit && hasSpecial)
             System.out.println("Excellent! Your password satisfies all recommended security requirements.");


        }
    }
