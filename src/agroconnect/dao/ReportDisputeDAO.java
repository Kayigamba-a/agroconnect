package agroconnect.dao;

import agroconnect.model.ReportDispute;
import agroconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ReportDisputeDAO {

    public boolean createReport(int reporterId, int reportedUserId, String reason) {
        String sql = "INSERT INTO Reports_and_Disputes (reporter_id, reported_user_id, reason) VALUES (?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, reporterId);
            ps.setInt(2, reportedUserId);
            ps.setString(3, reason);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<ReportDispute> getAllReports() {
        List<ReportDispute> reports = new ArrayList<>();
        String sql = "SELECT * FROM Reports_and_Disputes";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                ReportDispute r = new ReportDispute();
                r.setReportId(rs.getInt("report_id"));
                r.setReporterId(rs.getInt("reporter_id"));
                r.setReportedUserId(rs.getInt("reported_user_id"));
                r.setReason(rs.getString("reason"));
                r.setAdminAction(rs.getString("admin_action"));
                r.setStatus(rs.getString("status"));
                r.setAdminNotes(rs.getString("admin_notes"));
                r.setReportedAt(rs.getString("reported_at"));
                reports.add(r);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return reports;
    }
}
