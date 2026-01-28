import java.util.Scanner;

public class Main {

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Qual a sua altura? ");
        float altura = scanner.nextFloat();
        System.out.println("Qual o seu peso? ");
        float peso = scanner.nextFloat();

    float imc = peso/(altura * altura);
        System.out.printf("%.1f%n", imc); // essa é a resposta q mostra apenas uma casa decimal

    if (imc <= 18.5){
        System.out.println("Abaixo do peso");

    }else if (imc >= 18.6 && imc <= 24.9){
        System.out.println("Peso ideal");
        
    } else if (imc >= 25.0 && imc <= 29.9) {
        System.out.println("Levemente acima do peso");
        
    } else if (imc >= 30.0 && imc <= 34.9) {
        System.out.println("Obesidade GRAU 1");
        
    } else if (imc >= 35.0 && imc <= 39.9) {
        System.out.println("Obesidade GRAU 2");
        
    }else if (imc > 40.0){
        System.out.println("Obesidade GRAU 3");

    }

    }
}
