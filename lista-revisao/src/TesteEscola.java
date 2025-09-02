public class TesteEscola {
    public static void main(String[] args) {
        Escola escola = new Escola();

        //criando objetos de aluno para adicionar na escola, um por um inicialmente
        Aluno aluno1 = new Aluno("Ana", 20, 11, 9876, 4321);
        Aluno aluno2 = new Aluno("Carlos", 22, 21, 1234, 5678);
        Aluno aluno3 = new Aluno("Mariana", 19, 31, 4321, 8765);
        Aluno aluno4 = new Aluno("Lucas", 21, 41, 6789, 1234);
        Aluno aluno5 = new Aluno("Fernanda", 23, 51, 3456, 7890);
        Aluno aluno6 = new Aluno("Felipe",19,19,99980,4971);

        //criando mais objetos de aluno, para adicionar ao mesmo tempo na escola
        Aluno aluno7 = new Aluno("Pedro", 24, 61, 1111, 2222);
        Aluno aluno8 = new Aluno("Julia", 18, 71, 3333, 4444);
        Aluno aluno9 = new Aluno("Rafael", 20, 81, 5555, 6666);
        Aluno aluno10 = new Aluno("Beatriz", 22, 91, 7777, 8888);
        Aluno aluno11 = new Aluno("Gustavo", 19, 31, 9999, 0000);
        Aluno[] novosAlunos = new Aluno[]{aluno7,aluno8,aluno9,aluno10,aluno11};

        //usando o método que adiciona um aluno por vez
        escola.adicionarAluno(aluno1);
        escola.adicionarAluno(aluno2);
        escola.adicionarAluno(aluno3);
        escola.adicionarAluno(aluno4);
        escola.adicionarAluno(aluno5);
        escola.adicionarAluno(aluno6);
        //metodo que adiciona varios de uma vez
        escola.adicionarAlunos(novosAlunos);

        //imprime os nomes dos alunos
        escola.imprimirNomes();
        //imprime os nomes dos alunos com menos de 22 anos
        escola.imprimirNomesMenores(22);
        //criando lista de String que recebe com nomes ordenados por idade
        String[] listaOrdenada = escola.ordenarAlunosMaisNovos();
        //imprimindo a nova lista, ordenada
        System.out.println("\nLista de alunos, do mais novo para o mais velho");
        for(String s: listaOrdenada){
            System.out.println(s);
        }
        //remove alunos com nome Felipe
        escola.removeAluno("Felipe");
        //verificando
        escola.imprimirNomes();
    }
}
