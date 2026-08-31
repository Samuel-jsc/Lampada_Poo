/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package samuel.com.lampada;


public class Lampada {

    public static void main(String[] args) {
        
        luz c1 = new luz ("Amarela", 40);
        luz c2 = new luz ("Branca", 60);
        
        c1.ligar();
        c1.status();
        c1.iluminar();
        c1.linha();
        c2.desligar();
        c2.status();
        c2.iluminar();
        c2.linha();
        
        
    }
}

