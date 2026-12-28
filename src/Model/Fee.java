package Model;

import java.time.LocalDate;

public class Fee {

    private int feeId;
    private int studentId;
    private String feeType;
    private double totalAmount;
    private double paidAmount;
    private LocalDate paymentDate;
    private String paymentStatus;

    // Constructor
    public Fee(int feeId, int studentId, String feeType,
               double totalAmount, double paidAmount,
               LocalDate paymentDate, String paymentStatus) {

        this.feeId = feeId;
        this.studentId = studentId;
        this.feeType = feeType;
        this.totalAmount = totalAmount;
        this.paidAmount = paidAmount;
        this.paymentDate = paymentDate;
        this.paymentStatus = paymentStatus;
    }

    // Getters and Setters

    public int getFeeId() {
        return feeId;
    }

    public void setFeeId(int feeId) {
        this.feeId = feeId;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getFeeType() {
        return feeType;
    }

    public void setFeeType(String feeType) {
        this.feeType = feeType;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }

    public double getPaidAmount() {
        return paidAmount;
    }

    public void setPaidAmount(double paidAmount) {
        this.paidAmount = paidAmount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    // Calculate pending amount
    public double getPendingAmount() {
        return totalAmount - paidAmount;
    }

    // toString()
    @Override
    public String toString() {

        return "Fee ID: " + feeId +
               "\nStudent ID: " + studentId +
               "\nFee Type: " + feeType +
               "\nTotal Amount: " + totalAmount +
               "\nPaid Amount: " + paidAmount +
               "\nPending Amount: " + getPendingAmount() +
               "\nPayment Date: " + paymentDate +
               "\nPayment Status: " + paymentStatus;
    }
}