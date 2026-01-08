/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package letterdeliverysystem;

import java.util.ArrayList;

/**
 *
 * @author feyza
 */
public class PostOffice {

    private Mail[] mailArray;
    private int mailCount;
    private ArrayList<Mail> mailList;

    public PostOffice() {
        mailArray = new Mail[100];       
        mailCount = 0;          
        mailList = new ArrayList<>();      
    }

    public void addMail(Mail mail) {

     
        if (mailCount < mailArray.length) {
            mailArray[mailCount] = mail;
            mailCount++;
        }

        
        mailList.add(mail);
    }

    public int countDeliveredMails() {
        int count = 0;

        for (Mail m : mailList) {
            if (m.getStatus().equals("DELIVERED")) {
                count++;
            }
        }
        return count;
    }

    public int countUndeliveredMails() {
        int count = 0;

        for (Mail m : mailList) {
            if (!m.getStatus().equals("DELIVERED")) {
                count++;
            }
        }
        return count;
    }

    public double averageFee() {
        if (mailList.isEmpty()) {
            return 0;
        }

        double total = 0;
        for (Mail m : mailList) {
            total += m.calculateFee();
        }
        return total / mailList.size();

    }
}
