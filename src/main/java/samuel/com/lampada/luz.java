
package samuel.com.lampada;

public class luz {
    
    private String cor;
    private boolean ligada;
    private int potencia;
    
    
    
    public luz(String cor, int potencia) {
        this.cor = cor;
        this.potencia = potencia;                      
    }

    
    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public boolean isLigada() {
        return ligada;
    }

    public void setLigada(boolean ligada) {
        this.ligada = ligada;
    }

    public int getPotencia() {
        return potencia;
    }

    public void setPotencia(int potencia) {
        this.potencia = potencia;
    }

    
    public void ligar (){
        this.ligada = true;
    }
    
    public void desligar (){
        this.ligada = false;
    }
    
    public void status (){
        System.out.println("Cor: " + this.getCor());
        System.out.println("Potencia: " + this.getPotencia());
        System.out.println("Ligada : " + (this.ligada ? "Sim" : "Não "));
        
    }
    
    public void iluminar(){
        if (this.ligada == true){
            System.out.println("A lâmpada está iluminando !");
        } else {
            System.out.println("Não Consigo iluminar, a lâmpada está desligada! ");
        }
    }
    public void linha (){
        System.out.println("-".repeat(30));
    }
    
}
