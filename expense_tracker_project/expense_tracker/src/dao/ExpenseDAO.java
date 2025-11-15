package dao;

import model.Expense;
import util.DBConnection;
import java.sql.*;

public class ExpenseDAO {

    public void addExpense(Expense e) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO expenses(amount, category, date, note) VALUES (?, ?, ?, ?)"
            );
            ps.setDouble(1, e.getAmount());
            ps.setString(2, e.getCategory());
            ps.setString(3, e.getDate());
            ps.setString(4, e.getNote());
            ps.executeUpdate();
            System.out.println("Expense added!");
        } catch(Exception ex) { ex.printStackTrace(); }
    }

    public void viewAllExpenses() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM expenses");
            while(rs.next()) {
                System.out.println(
                    rs.getInt(1)+" | "+rs.getDouble(2)+" | "+
                    rs.getString(3)+" | "+rs.getString(4)+" | "+rs.getString(5)
                );
            }
        } catch(Exception ex) { ex.printStackTrace(); }
    }

    public void viewByCategory(String cat) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM expenses WHERE category=?");
            ps.setString(1, cat);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                System.out.println(
                    rs.getInt(1)+" | "+rs.getDouble(2)+" | "+
                    rs.getString(3)+" | "+rs.getString(4)+" | "+rs.getString(5)
                );
            }
        } catch(Exception ex) { ex.printStackTrace(); }
    }

    public void deleteExpense(int id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement("DELETE FROM expenses WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Deleted!");
        } catch(Exception ex) { ex.printStackTrace(); }
    }

    public void updateExpense(int id, double amt, String cat, String date, String note) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE expenses SET amount=?, category=?, date=?, note=? WHERE id=?"
            );
            ps.setDouble(1, amt);
            ps.setString(2, cat);
            ps.setString(3, date);
            ps.setString(4, note);
            ps.setInt(5, id);
            ps.executeUpdate();
            System.out.println("Updated!");
        } catch(Exception ex) { ex.printStackTrace(); }
    }

    public void monthlySummary() {
        try (Connection con = DBConnection.getConnection()) {
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(
                "SELECT SUM(amount) FROM expenses WHERE MONTH(date)=MONTH(CURDATE())"
            );
            if(rs.next()) System.out.println("Total this month: "+rs.getDouble(1));
        } catch(Exception ex) { ex.printStackTrace(); }
    }
}
