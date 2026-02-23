
package controller;

public class Metodos {
    public Metodos(){
        super();
    }
    
   public int MultiplicaSoma(int a, int b){
       int resultado = 0;
       for(a=a; a>0 ;a--){
           resultado += b;
       }
       return resultado;
   }

}
