public class Aprovacao {

    public static void main(String args[]){


        System.out.println("------");
        resultadoAprovacao(aprovacaoSemestral(100, 20, -8, 6));

        System.out.println("------");
        resultadoAprovacao(aprovacaoSemestral(100, 26, 8, 6));

        System.out.println("------");
        resultadoAprovacao(aprovacaoSemestral(0, 26, 8, 6));


    }

    public static int aprovacaoSemestral( int totalAulas, int faltas, double nota, double notaMinima){

        double quantidadeMaximaDeFaltas =  0.25 * totalAulas;

        if (totalAulas <=0 || faltas < 0 || notaMinima < 0 || nota < 0) {
            return -1;
        } if (totalAulas > quantidadeMaximaDeFaltas && faltas < quantidadeMaximaDeFaltas && nota >= notaMinima){
            return 1;
        } else {
            return 0;
        }
    }

    public static void resultadoAprovacao (int resultado) {

        switch (resultado){
            case -1:
                System.out.println("Erro. Parâmetro inválido!");
                break;
            case 1:
                System.out.println("Aprovado(a)!");
                break;
            case 0:
                System.out.println("Reprovado(a)!");
                break;
            default:
                System.out.println("Resultado inválido!");
        }
    }
}
