public class Main {
    
    public static void main(String[] agrs){

    Livro livro1 = new Livro(" Mussashi","Autor Miamoto",true);
   

    Usuario usuario1 = new Usuario("Thierry ");
   

    Biblioteca biblioteca = new Biblioteca();

    biblioteca.emprestarLivro(livro1, usuario1);

    Emprestimo emprestimo = new Emprestimo(livro1, usuario1);
    emprestimo.realizarEmprestimo();
    

    }
}
