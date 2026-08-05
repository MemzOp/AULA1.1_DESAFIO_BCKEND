import static java.lang.IO.*;
public class Editora {
    public String Livro;
    public Double preco;
    public String catalogo;

    public Editora(String livro, Double preco, String catalogo) {
        Livro = livro;
        this.preco = preco;
        this.catalogo = catalogo;
    }

    public void cadastrargenero(String cadastrandogenero) {
        println("Cadastrando o Livro e o Genêro dele...");
    }
    public void cadastroconcluido(String cadastrorealizado){
        println("Seu livro: " + cadastrorealizado + " Foi realizado!" );
    }
}
