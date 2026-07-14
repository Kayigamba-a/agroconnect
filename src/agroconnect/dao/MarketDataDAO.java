package agroconnect.dao;

import agroconnect.util.DBConnection;

import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class MarketDataDAO {

    public DefaultTableModel getPriceTrendsTableModel() {
        String[] cols = {"ID", "Category", "Average Price", "Flagged", "Flag Reason", "Updated At"};
        DefaultTableModel model = new DefaultTableModel(cols, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        String sql = "SELECT * FROM Price_Trends ORDER BY trend_id";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("trend_id"),
                        rs.getString("category_name"),
                        rs.getDouble("average_price"),
                        rs.getBoolean("is_flagged") ? "YES" : "NO",
                        rs.getString("flag_reason"),
                        rs.getTimestamp("updated_at")
                });
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return model;
    }

    public boolean updateAveragePrice(int trendId, double newPrice) {
        String sql = "UPDATE Price_Trends " +
                "SET average_price = ?, is_flagged = FALSE, flag_reason = NULL, updated_at = CURRENT_TIMESTAMP " +
                "WHERE trend_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDouble(1, newPrice);
            ps.setInt(2, trendId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean flagAveragePrice(int trendId, String reason) {
        String sql = "UPDATE Price_Trends SET is_flagged = TRUE, flag_reason = ?, updated_at = CURRENT_TIMESTAMP WHERE trend_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, reason);
            ps.setInt(2, trendId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean updatePrice(int trendId, double newPrice) {
        return updateAveragePrice(trendId, newPrice);
    }

    public boolean flagPrice(int trendId, boolean flagged) {
        String sql = "UPDATE Price_Trends SET is_flagged = ?, updated_at = CURRENT_TIMESTAMP WHERE trend_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setBoolean(1, flagged);
            ps.setInt(2, trendId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public int getTrendIdByCategory(String categoryName) {
        String sql = "SELECT trend_id FROM Price_Trends WHERE category_name = ? LIMIT 1";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, categoryName);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("trend_id");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return -1;
    }
}
