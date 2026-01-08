/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package letterdeliverysystem;

/**
 *
 * @author feyza
 */
public class Package extends Mail {

    private boolean fragile;

    public Package(int id, Customer sender, Customer receiver, double weight, boolean fragile) {
        super(id, sender, receiver, weight);
        this.fragile = fragile;
    }

    public boolean isFragile() {
        return fragile;

    }

    @Override
    public double calculateFee() {
        double baseFee = 10;
        double weightFee = weight * 0.2;

        if (fragile) {
            baseFee += 5;         
        }

        return baseFee + weightFee;

    }

}
