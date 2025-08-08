import javax.swing.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner entrada = new Scanner(System.in);
        Scanner compra = new Scanner(System.in);
        double saldo = 300.00;

        while(true){
            System.out.println("o seu saldo atual é: " + saldo);
            JOptionPane.showMessageDialog(
                    null,
                    ("o seu saldo atual é: " + saldo),
                    "Saldo atual",
                    JOptionPane.PLAIN_MESSAGE
            );


            System.out.println("qual é o valor da sua compra?: ");

            String valor = JOptionPane.showInputDialog(
                    null,
                    "Digite o valor da sua compra",
                    "VALOR DA COMPRA",
                    JOptionPane.QUESTION_MESSAGE



            );
            double opValor = Double.parseDouble(valor);
//            double opValor = compra.nextDouble();


            double total = saldo - opValor;

            if(saldo < opValor){

                JOptionPane.showMessageDialog(
                        null,
                        "Saldo insuficiente",
                        "ERRO",
                        JOptionPane.ERROR_MESSAGE
                );


                JOptionPane.showMessageDialog(
                        null,
                        "operacao cancelada",
                        "cancel",
                        JOptionPane.INFORMATION_MESSAGE
                );
//                System.out.println("operação cancelada");
                break;
            }

            System.out.println("seu saldo ficou: " + total);

            saldo = total;

            System.out.println("deseja fazer outra compra?(s/n): ");
            String res = entrada.nextLine();

            if(res.equalsIgnoreCase("n")){
                JOptionPane.showMessageDialog(null, "operacao finalizada");
                break;
            }

        }
    }
}
