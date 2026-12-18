/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package toysrent;

/**
 *
 * @author ASUS
 */
// Nama : Cinta Tambunan 
// NIM  : 41425030 
public class ReturnRecord {

    private String returnId;
    private RentalOrder order;
    private String returnDate;
    private String condition;
    private double fine;

    public ReturnRecord(String returnId, RentalOrder order,
                        String returnDate, String condition,
                        double fine) {

        this.returnId = returnId;
        this.order = order;
        this.returnDate = returnDate;
        this.condition = condition;
        this.fine = fine;
    }

    public double getFine() {
        return fine;
    }

    public void displayReturn() {
        System.out.println("Return ID   : " + returnId);
        System.out.println("Order ID    : " + order.getOrderId());
        System.out.println("Return Date : " + returnDate);
        System.out.println("Condition   : " + condition);
        System.out.println("Fine        : Rp " + fine);
    }
}
