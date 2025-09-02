import java.util.ArrayList;
import java.util.Comparator;

public class Escola {

    ArrayList<Aluno> alunos = new ArrayList<Aluno>();
    int quantidade = 0;
    //metodo para adicionar um aluno
    void adicionarAluno(Aluno aluno){
        alunos.add(aluno);
        quantidade ++;
    }
    //metodo para adicionar varios alunos
    void adicionarAlunos(Aluno[] alunos){
        for(Aluno a:alunos){
            adicionarAluno(a);
        }
    }
    //metodo para imprimir os nomes
    void imprimirNomes(){

        System.out.println("\nNomes dos alunos cadastrados");
        for (Aluno a : alunos){
            System.out.println("Nome :" + a.nome);
        }
    }
    //metodo para imprimir os nomes dos alunos com menos de 'max' anos
    void imprimirNomesMenores(int max){
        System.out.println("\nNomes dos alunos com menos de "+max+" anos");

        for(Aluno a :alunos){
            if(a.idade < max){
                 System.out.println("Nome :" + a.nome);
            }
        }
    }
    //metodo que ordena alunos pelas idade
    String[] ordenarAlunosMaisNovos(){
        //criei lista de String para retornar apenas os nomes, conforme o exercicio
        String[] listaOrdenada = new String[quantidade];
        //criei uma arrayList de copia, para nao mexer com a original
        ArrayList<Aluno> listaCopia = new ArrayList<Aluno>(alunos);
        //usei o metodo sort, com objeto Comparator para ordenar pela idade
        listaCopia.sort(Comparator.comparingInt(a -> a.idade));
        //registrei os nomes da ArrayList copia ordenada, para a lista de String 
        for(int i  = 0; i < quantidade;i ++){
            Aluno a = listaCopia.get(i);
            listaOrdenada[i] = a.nome;
        }

        return listaOrdenada;
    }

    void removeAluno(String n){
        System.out.println("\nTodos os alunos de nome "+ n + " serão removidos");
        System.out.println("Tenha em mente que apenas aqueles cadastrados exaatamente como "+ n+" serão removidos");
        //remove objetos de aluno da lista com nomes compativeis
        alunos.removeIf(a -> a.nome.equals(n));

    }


    
}
