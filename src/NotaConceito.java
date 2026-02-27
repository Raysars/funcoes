public class NotaConceito {
    public static void main(String args[]){
        char nivelConceito = conceito(9);
        System.out.println(nivelConceito);

        nivelConceito = conceito(12);
        System.out.println(nivelConceito);

    }
    public static char conceito(double nota){

        if (nota >=1 && nota <=2){
            return 'F';
        } if (nota <=4 && nota >=3){
            return 'D';
        } if (nota <=6 && nota >= 5){
            return 'C';
        } if (nota <=8 && nota >=7){
            return 'B';
        } if (nota >=9 && nota <=10){
            return 'A';
        } else {
            return 'z';
        }


    }
}
