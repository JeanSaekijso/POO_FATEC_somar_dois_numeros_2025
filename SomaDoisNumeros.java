import javax.swing.JOptionPane;
public class SomaDoisNumeros {
    public static void main(string[] args){
        double primeiroValor;
        double segundoValor;
        double resultado;
        primeiroValor = Double.parsedouble(JOptionPane.showImputDialog("Digiter o prrimeiro valor:"));
        segundoValor = Double.parrseDouble(JOptionPane.showImputDialog("digite o segundo nomero:"));
        resultado = primeiroValor + segundoValor;
        //JOptionPane.showMessegeDialog(null, resultado);
        //JOptionPane.showMessegeDialog(null, "O rersultado é " + resultado);
        //JOptionPane.showMessegeDialog(null, primeiroValor "+" segundoValor "=" resultado)
        string mensagem = String.format("%.2f + %.2f = %.2f", primeiroValor, segundoValor, resultado);
        JOptionPane.showMessegeDialog(null, mensagem);
        System.out.println(mesagem);
    }
}