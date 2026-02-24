package view;
import controller.Metodos;
import javax.swing.JOptionPane;
public class Principal {
 public static void main(String[] args){
   Metodos m = new Metodos();     
   int a = Integer.parseInt(JOptionPane.showInputDialog("Digite um número: "));
   int b = Integer.parseInt(JOptionPane.showInputDialog("Digite outro número: "));   
   int resultado = 0;
   System.out.println(m.MultiplicaSoma(a, b, resultado));
 }    
}

