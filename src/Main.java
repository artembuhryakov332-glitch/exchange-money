
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        textMessages();
        ending();
    }

    static void textMessages() {
        System.out.println("Напишите сумму, которую необходимо сконвертировать: ");
        Scanner scanner1 = new Scanner(System.in);
        double inputSum = scanner1.nextFloat();
        System.out.println("Выберете валюту:\n1.USD\n2.EUR");
        int inputMoney = scanner1.nextInt();
        String finalResult = transfer(inputSum,inputMoney);
        System.out.println(finalResult + " (с учетом округления до сотых)");
    }

    static String transfer(double inputSum, int inputMoney) {
        switch (inputMoney) {
            case 1:
                double resultUSD = inputSum * 0.012431;
                return String.format("%.2f", resultUSD);
            case 2:
                double resultEUR = inputSum * 0.010713;
                return String.format("%.2f", resultEUR);
            default:
                return "0";
        }
    }
    static void ending (){
        System.out.println("Хотите продолжить?");
        Scanner scanner2 = new Scanner(System.in);
        String inputEnding = scanner2.nextLine();
        if (inputEnding.equalsIgnoreCase("да")){
            textMessages();
            ending();
        }
        else if (inputEnding.equalsIgnoreCase("нет")){
            System.out.println("Пока!");
        }
    }
}
