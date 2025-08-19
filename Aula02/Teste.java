import java.util.Scanner; //O que é esse import?

public class Teste {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); //Estudar essa linha

        double[] consumo = new double[5]; 

        for(int i = 0; i < consumo.length; i++ ){ //.length --> tamanho do vetor//
            System.out.printf("Consumo %d: ", (i+1));
            consumo[i] = entrada.nextDouble();
        }
        int quantidade = 0;
        for(double i: consumo){
            if(i > 5000){
                System.out.printf("Valor acima: %f", i);
                quantidade++;
            }
        } 
        System.out.printf("%d", quantidade);
        entrada.close();
    }
}