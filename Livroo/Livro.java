public class Livro {
    
private String titulo;
private String autor;
private boolean disponivel;

public Livro(String titulo, String autor, boolean disponivel) {
    this.titulo = titulo;
    this.autor = autor;
    this.disponivel = true;
}
public void devolver(){
    this.disponivel = true;
}

public void emprestar(){
    this.disponivel = false;
}

public String getTitulo() {
    return titulo;
}

public void setTitulo(String titulo) {
    this.titulo = titulo;
}

public String getAutor() {
    return autor;
}

public void setAutor(String autor) {
    this.autor = autor;
}

public boolean isDisponivel() {
    return disponivel;
}





    
}
