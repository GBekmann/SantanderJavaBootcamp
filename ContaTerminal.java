import java.util.Scanner; //Para Input de dados
import java.text.NumberFormat; //Para formatação de números
import java.util.Locale; //Para basear textos e linguagem com localidade geográfica (Moedas, Datas e etc...)


// Exercício 1 =  Simulando Uma Conta Bancária Através Do Terminal/Console


//Falta terminar as mensagens output...

public class ContaTerminal {
    
    public static void main(String[] args){
        
        //Imports
    Scanner scanner = new Scanner(System.in); 

        System.out.println("Informe seu nome completo:");
        String clientName = scanner.nextLine(); //Input do nome completo do cliente
        String firstName = clientName.split(" ")[0]; //Separando o primeiro nome do nome completo
        
        System.out.println("Informe o número de sua Agência bancária");
        var clientAgency = scanner.nextLine(); //Input da agência

        System.out.println("Informe o número de sua conta bancária");
        int clientAccount = scanner.nextInt();


    //Saldo aleatório e formatação usando imports de local e de formatação
    Float clientBalance = (float) (Math.random() * 15000.00f);
        NumberFormat currencyFormat = NumberFormat.getCurrencyInstance(new Locale ("PT","BR")); //Formatação numérica
        String formattedBalance = currencyFormat.format(clientBalance); //


        
        //Outputs
       
        System.out.println("|=================================================================================|");
        System.out.println("|  </DIO BANK> - Digital Innovation One - Java Exercise                           |");
         System.out.println("|=================================================================================|\n");
         System.out.printf(" Welcome to your homepage, %s \n", firstName );
         System.out.println("===================================================================================");
         System.out.println("Here's some information about your account \n");
         System.out.printf("Titular name: %s\n", clientName);
         System.out.printf("Total balance: %s\n\n", formattedBalance);  //Devido a utilização dos imports de localidade e formatação. Deve-se utilizar String
         System.out.println("===================================================================================");
         System.out.println("Account informations:\n");
         System.out.printf("Client Agency: %s\n", clientAgency , "\n");
         System.out.printf("Client Account: %s\n\n", clientAccount);
        };
    }
