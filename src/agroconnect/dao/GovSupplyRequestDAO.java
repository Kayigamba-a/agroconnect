package agroconnect.dao;

import agroconnect.model.GovSupplyRequest;
import agroconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GovSupplyRequestDAO {

    public boolean submitRequest(GovSupplyRequest request) {
        String sql = "INSERT INTO Gov_Supply_Requests (farmer_id, supply_type, details, quantity_needed, request_status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, request.getFarmerId());
            ps.setString(2, request.getSupplyType());
            ps.setString(3, request.getDetails());
            ps.setInt(4, request.getQuantityNeeded());
            ps.setString(5, request.getRequestStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<GovSupplyRequest> getAllRequests() {
        List<GovSupplyRequest> requests = new ArrayList<>();
        String sql = "SELECT * FROM Gov_Supply_Requests";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                GovSupplyRequest r = new GovSupplyRequest();
                r.setRequestId(rs.getInt("request_id"));
                r.setFarmerId(rs.getInt("farmer_id"));
                r.setSupplyType(rs.getString("supply_type"));
                r.setDetails(rs.getString("details"));
                r.setQuantityNeeded(rs.getInt("quantity_needed"));
                r.setRequestStatus(rs.getString("request_status"));
                requests.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return requests;
    }

    public boolean updateRequestStatus(int requestId, String status) {
        String sql = "UPDATE Gov_Supply_Requests SET request_status = ? WHERE request_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, requestId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
