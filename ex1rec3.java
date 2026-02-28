import javax.swing.JOptionPane;
public class ex1rec3 {

    public static int contarDigitos(int n) {

        // Se o número for menor que 10, ele possui apenas 1 dígito.
        if (n < 10) {
            return 1;
        }
       
        // f(n) = 1 + f(n / 10)
        // A cada chamada removemos um dígito dividindo por 10.
        return 1 + contarDigitos(n / 10);
    }

    public static void main(String[] args) {

        int numero = Integer.parseInt(
                JOptionPane.showInputDialog("Digite um número inteiro:")
        );

        // Se for negativo, transforma em positivo
        if (numero < 0) {
            numero = -numero;
        }

        int quantidade = contarDigitos(numero);

        JOptionPane.showMessageDialog(null,
                "Quantidade de dígitos: " + quantidade);
    }
}