package Manager;

import DAO.FeeDAO;
import Model.Fee;

import java.time.LocalDate;
import java.util.ArrayList;

public class FeeManager {

    private ArrayList<Fee> feeList;
    private FeeDAO feeDAO;

    public FeeManager() {
        feeDAO = new FeeDAO();
        feeList = feeDAO.getAllFees();
    }

    // Automatically calculate payment status
    private String calculateStatus(double totalAmount, double paidAmount) {

        if (paidAmount == 0) {
            return "PENDING";
        } 
        else if (paidAmount == totalAmount) {
            return "PAID";
        } 
        else {
            return "PARTIAL";
        }
    }

    // Validate fee details
    private boolean validateFee(int studentId, String feeType,
                                double totalAmount, double paidAmount,
                                LocalDate paymentDate) {

        if (studentId <= 0) {
            System.out.println("Invalid Student ID!");
            return false;
        }

        if (feeType == null || feeType.trim().isEmpty()) {
            System.out.println("Fee type cannot be empty!");
            return false;
        }

        if (totalAmount <= 0) {
            System.out.println("Total amount must be greater than zero!");
            return false;
        }

        if (paidAmount < 0 || paidAmount > totalAmount) {
            System.out.println("Invalid paid amount!");
            return false;
        }

        if (paymentDate == null) {
            System.out.println("Payment date cannot be empty!");
            return false;
        }

        return true;
    }

    // 1. ADD FEE
    public boolean addFee(int studentId, String feeType,
                          double totalAmount, double paidAmount,
                          LocalDate paymentDate) {

        if (!validateFee(studentId, feeType, totalAmount,
                         paidAmount, paymentDate)) {
            return false;
        }

        String status = calculateStatus(totalAmount, paidAmount);

        Fee fee = new Fee(
                0,
                studentId,
                feeType,
                totalAmount,
                paidAmount,
                paymentDate,
                status
        );

        if (feeDAO.addFee(fee)) {
            feeList = feeDAO.getAllFees();
            System.out.println("Fee added successfully!");
            return true;
        }

        System.out.println("Failed to add fee!");
        return false;
    }

    // 2. VIEW ALL FEES
    public void viewAllFees() {

        feeList = feeDAO.getAllFees();

        if (feeList.isEmpty()) {
            System.out.println("No fee records found!");
            return;
        }

        for (Fee fee : feeList) {
            System.out.println("--------------------------");
            System.out.println(fee);
        }
    }

    // 3. SEARCH FEE
    public void searchFee(int feeId) {

        Fee fee = feeDAO.searchFee(feeId);

        if (fee == null) {
            System.out.println("Fee record not found!");
        } else {
            System.out.println(fee);
        }
    }

    // 4. UPDATE FEE
    public boolean updateFee(int feeId, int studentId,
                             String feeType, double totalAmount,
                             double paidAmount, LocalDate paymentDate) {

        if (!validateFee(studentId, feeType, totalAmount,
                         paidAmount, paymentDate)) {
            return false;
        }

        String status = calculateStatus(totalAmount, paidAmount);

        Fee fee = new Fee(
                feeId,
                studentId,
                feeType,
                totalAmount,
                paidAmount,
                paymentDate,
                status
        );

        if (feeDAO.updateFee(feeId, fee)) {
            feeList = feeDAO.getAllFees();
            System.out.println("Fee updated successfully!");
            return true;
        }

        System.out.println("Failed to update fee!");
        return false;
    }

    // 5. DELETE FEE
    public boolean deleteFee(int feeId) {

        if (feeDAO.deleteFee(feeId)) {
            feeList = feeDAO.getAllFees();
            System.out.println("Fee deleted successfully!");
            return true;
        }

        System.out.println("Fee record not found!");
        return false;
    }
}