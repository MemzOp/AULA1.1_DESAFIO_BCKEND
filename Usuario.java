import static java.lang.IO.*;
public class Usuario {
    public String nome;
    protected String senha;
    public String email;
    public int telefone;

    public Usuario(String nome, String senha, String email, int telefone) {
        this.nome = nome;
        this.senha = senha;
        this.email = email;
        this.telefone = telefone;
    }

    public void comprarlivro(String comprarlivro) {
        println("Comprando o livro " + comprarlivro);

    }
    public void livrocomprado(String livrocomprados){
        println("Livro comprado " + livrocomprados + " Compra realizada com sucesso!");

    }
}
