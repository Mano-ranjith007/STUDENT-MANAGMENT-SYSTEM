package DAO;

import Model.Fee;

import java.sql.*;
import java.util.ArrayList;

public class FeeDAO {

    // 1. ADD FEE
    public boolean addFee(Fee fee) {

        String sql = "INSERT INTO fees " +
                "(student_id, fee_type, total_amount, paid_amount, payment_date, payment_status) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, fee.getStudentId());
                ps.setString(2, fee.getFeeType());
                ps.setDouble(3, fee.getTotalAmount());
                ps.setDouble(4, fee.getPaidAmount());
                ps.setDate(5, Date.valueOf(fee.getPaymentDate()));
                ps.setString(6, fee.getPaymentStatus());

                int rows = ps.executeUpdate();

                return rows > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error adding fee!");
            e.printStackTrace();
        }

        return false;
    }


    // 2. VIEW ALL FEES
    public ArrayList<Fee> getAllFees() {

        ArrayList<Fee> feeList = new ArrayList<>();

        String sql = "SELECT * FROM fees";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return feeList;
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Date paymentDate = rs.getDate("payment_date");

                    Fee fee = new Fee(
                            rs.getInt("fee_id"),
                            rs.getInt("student_id"),
                            rs.getString("fee_type"),
                            rs.getDouble("total_amount"),
                            rs.getDouble("paid_amount"),
                            paymentDate != null ? paymentDate.toLocalDate() : null,
                            rs.getString("payment_status")
                    );

                    feeList.add(fee);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error viewing fees!");
            e.printStackTrace();
        }

        return feeList;
    }


    // 3. SEARCH FEE
    public Fee searchFee(int feeId) {

        String sql = "SELECT * FROM fees WHERE fee_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return null;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, feeId);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        Date paymentDate = rs.getDate("payment_date");

                        return new Fee(
                                rs.getInt("fee_id"),
                                rs.getInt("student_id"),
                                rs.getString("fee_type"),
                                rs.getDouble("total_amount"),
                                rs.getDouble("paid_amount"),
                                paymentDate != null ? paymentDate.toLocalDate() : null,
                                rs.getString("payment_status")
                        );
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Error searching fee!");
            e.printStackTrace();
        }

        return null;
    }


    // 4. UPDATE FEE
    public boolean updateFee(int feeId, Fee fee) {

        String sql = "UPDATE fees SET student_id = ?, fee_type = ?, " +
                "total_amount = ?, paid_amount = ?, payment_date = ?, " +
                "payment_status = ? WHERE fee_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, fee.getStudentId());
                ps.setString(2, fee.getFeeType());
                ps.setDouble(3, fee.getTotalAmount());
                ps.setDouble(4, fee.getPaidAmount());
                ps.setDate(5, Date.valueOf(fee.getPaymentDate()));
                ps.setString(6, fee.getPaymentStatus());
                ps.setInt(7, feeId);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error updating fee!");
            e.printStackTrace();
        }

        return false;
    }


    // 5. DELETE FEE
    public boolean deleteFee(int feeId) {

        String sql = "DELETE FROM fees WHERE fee_id = ?";

        try (Connection con = DBConnection.getConnection()) {

            if (con == null) {
                return false;
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {

                ps.setInt(1, feeId);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Error deleting fee!");
            e.printStackTrace();
        }

        return false;
    }
}