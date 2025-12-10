import javax.swing.JOptionPane;
public class SomaDoisNumeros {
    public static void main(String[] args){
        double primeiroValor;
        double segundoValor;
        double resultado;
        primeiroValor = Double.parseDouble(JOptionPane.showInputDialog("Digiter o prrimeiro valor:"));
        segundoValor = Double.parseDouble(JOptionPane.showInputDialog("digite o segundo nomero:"));
        resultado = primeiroValor + segundoValor;
        //JOptionPane.showMessegeDialog(null, resultado);
        //JOptionPane.showMessegeDialog(null, "O rersultado é " + resultado);
        String mensagem = String.format("%.2f + %.2f = %.2f", primeiroValor, segundoValor, resultado);
        JOptionPane.showMessageDialog(null, mensagem);
        System.out.println(mensagem);
    }
}