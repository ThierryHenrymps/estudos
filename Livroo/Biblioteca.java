public class Biblioteca {

    public void emprestarLivro(Livro livro, Usuario usuario){
       Emprestimo emprestimo = new Emprestimo(livro, usuario);
       emprestimo.realizarEmprestimo();
    }


    
}
