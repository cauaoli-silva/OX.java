public class OX {
    public static void main(String[] args) {
        
        if (args.length != 1) {
            System.out.println("Você precisa digitar um número inteiro.");
            return; 
        }

        int numero;

       
        try {
            numero = Integer.parseInt(args[0]);
        } catch (NumberFormatException e) {
            System.out.println("Você precisa digitar um número inteiro válido.");
            return; 
        }

        
        if (numero % 2 == 0) {
            System.out.printf("Você digitou %d, que é par, então a letra é O%n", numero);
        } else {
            System.out.printf("Você digitou %d, que é ímpar, então a letra é X%n", numero);
        }
        System.out.println("Criado por [caua]");
    }
}