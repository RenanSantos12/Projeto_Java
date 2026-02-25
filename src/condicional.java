public class condicional {
    public static void main(String[] args) {
        boolean plano = true;
        int anoDeLancamento = 2021;
        String tipoPlano = "Plus";

        if (anoDeLancamento >= 2022){
            System.out.println("Filme atual");
        }
        else {
            System.out.println("Filme antigo");
        }

        if (plano == true || tipoPlano.equals("Plus")){
            System.out.println("Não paga para assistir");
        }
    }
}
