/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package letterdeliverysystem;

/**
 *
 * @author feyza
 */
public class PostOfficeTest {

    public static void main(String[] args) {

        
        Customer c1 = new Customer(1, "Halime", "İstanbul");
        Customer c2 = new Customer(2, "Meryem", "Ankara");

        
        PostOffice postOffice = new PostOffice();

        
        Mail m1 = new Letter(101, c1, c2, -2.0);
        Mail m2 = new Package(102, c2, c1, 5.0, true);
        Mail m3 = new Letter(103, c1, c2, 1.5);
        Mail m4 = new Letter(104, c2, c1); // ağırlık belirtilmeden
       

       
        postOffice.addMail(m1);
        postOffice.addMail(m2);
        postOffice.addMail(m3);
        postOffice.addMail(m4);

        
        System.out.println("Delivered mails: " + postOffice.countDeliveredMails());
        System.out.println("Undelivered mails: " + postOffice.countUndeliveredMails());
        System.out.println("Average fee: " + postOffice.averageFee());

    }
}
