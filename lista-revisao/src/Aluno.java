public class Aluno {
    String nome;
    int idade;
    Telefone telefone;

    public Aluno(String nome, int idade, int ddd, int prefixo, int mcdu){
        this.nome = nome;
        this.idade = idade;
        this.telefone = new Telefone(ddd,prefixo,mcdu);
    }
}
