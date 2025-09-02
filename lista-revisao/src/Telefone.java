public class Telefone{
    int ddd;
    int prefixo;
    int mcdu;

    String formataTelefone(){
        return "(" + ddd + ")" + prefixo + "-"+ mcdu;
    }

    public Telefone(int ddd,int prefixo,int mcdu){
        this.ddd = ddd;
        this.prefixo = prefixo;
        this.mcdu = mcdu;

    }
}