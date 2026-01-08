/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package letterdeliverysystem;

public class Letter extends Mail {

    public Letter(int id, Customer sender, Customer receiver, double weight) {
        super(id, sender, receiver, weight);
    }

    
    
    public Letter(int id, Customer sender, Customer receiver) {
        super(id, sender, receiver, 1.0); 
    }
    
    @Override
    public double calculateFee() {
        double baseFee=5;
        double weightFee= weight * 0.1;
        return baseFee+weightFee;

    }
}
