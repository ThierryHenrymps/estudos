import java.util.Scanner;
public class Transacoes {
    
    public static void deposito(Cliente cliente){
        
        Scanner input = new Scanner(System.in);
        System.out.println("Digite o valor de deposito");
        double valor = input.nextDouble();
        
        double novoSaldo = cliente.getSaldo() + valor;
        cliente.setSaldo(novoSaldo);
        System.out.println("seu saldo agora e "+cliente.getSaldo());
       
    }
   
}
