/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author seniorsalvaje
 */
public class Container {
    
    private int cantidad;
    
    public int contains () {
        return this.cantidad;
    }
    
    public Container () {
        this.cantidad = 0;
    }
    
    public void add (int amount) {
        
        if (amount < 0) {
            return;
        }
        
        this.cantidad += amount;
        if (this.cantidad > 100) {
            this.cantidad = 100;
        }
    }
    
    public void remove (int amount) {
        if (amount < 0) {
            return;
        }
        
        this.cantidad -= amount;
        
        if (this.cantidad < 0) {
            this.cantidad = 0;
        }
    }
    
    public String toString () {
        return  this.cantidad + "/100";
    }
    
}
