import static java.lang.IO.*;
public class Atendente {
    public int idfuncionario;
    public double saldoAtual;
    public String nome;

    public Atendente(int idfuncionario, double saldoAtual, String nome) {
        this.idfuncionario = idfuncionario;
        this.saldoAtual = saldoAtual;
        this.nome = nome;
    }

    public void consultarsaldocaixa(String titulolivro) {
        println("Buscando no estoque" + titulolivro);


    }

    public void venderlivro(String titulodolivro, double valor) {
        this.idfuncionario += valor;
        println("Venda do livro " + titulodolivro + " Venda realiazda com sucesso");
    }
}