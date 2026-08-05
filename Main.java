import static java.lang.IO.*;
void main () {
Editora editora = new Editora ("Cyberpunk 2077" , 49.99, "Ficção/RPG");

editora.cadastrargenero("RPG");
editora.cadastroconcluido("Cyberpunk 2077");

println("______________________________________");

Atendente atendente= new Atendente(1, 500.00, "Pedro");

atendente.consultarsaldocaixa("Cyberpunk 2077");
atendente.venderlivro("Cyberpunk 2077", 49.90);

    println("______________________________________");

Usuario usuario = new Usuario("Madu", "1234", "madu@gmail.com", 1199999999);

    usuario.comprarlivro("Cyberpunk 2077");
    usuario.livrocomprado("Cyberpunk 2077");
}
