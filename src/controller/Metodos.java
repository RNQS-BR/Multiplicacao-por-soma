
package controller;

public class Metodos {
    public Metodos(){
        super();
    }
    
   public int MultiplicaSoma(int a, int b, int resultado){
    if(a==0){
        return resultado;
    }else{
        return MultiplicaSoma(a-1,b, resultado+b);
    }
   }

}

