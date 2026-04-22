public class Mainn {
    
    public static void main(String[] agrs){

      Cliente cliente1 = new Cliente("Thierry", "14092423667", 1230);  
     // System.out.println(cliente1.getNome()+" seu cpf e : "+cliente1.getCpf()+ " seu saldo e " + cliente1.getSaldo());//
     Transacoes.deposito(cliente1);
    }
}
