/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package letterdeliverysystem;

public abstract class Mail {

    protected int id;
    protected Customer sender;
    protected Customer receiver;
    protected double weight;
    protected String status;

    public Mail(int id, Customer sender, Customer receiver, double weight) {
        this.id = id;
        this.sender = sender;
        this.receiver = receiver;
        this.weight = weight;
        this.status = "CREATED";
    }

    public int getId() {
        return id;
    }

    public Customer getSender() {
        return sender;
    }

    public Customer getReceiver() {
        return receiver;
    }

    public double getWeight() {
        return weight;
    }

    public String getStatus() {
        return status;
    }

    public abstract double calculateFee();

}
