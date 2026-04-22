import java.util.Scanner;
public class Emprestimo {

    private Livro livro;
    private Usuario Usuario;

    public Emprestimo(Livro livro, Usuario usuario) {
        this.livro = livro;
        this.Usuario = usuario;

    }

    Scanner input = new Scanner(System.in);
    

    public void realizarEmprestimo(){
        if(this.livro.isDisponivel()){
            this.livro.emprestar();
            System.out.println(Usuario.getNome() + "pegou o livro" + livro.getTitulo());
        } else {

            System.out.println("Livro indisponível");
            System.out.println("Deseja devolver? Digite 1");

            int num = input.nextInt();
            livro.devolver();
            System.out.println("Livro devolvido com sucesso");
           } 
           
    }   

    
}

