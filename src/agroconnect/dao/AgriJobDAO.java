package agroconnect.dao;

import agroconnect.model.AgriJob;
import agroconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgriJobDAO {
    public static final String[] SERVICE_TYPES = {"TRANSPORT", "LABOR", "MACHINERY", "SUPPLIES"};
    public static final String[] JOB_STATUSES = {"OPEN", "FILLED", "EXPIRED"};

    public boolean addJob(AgriJob job) {
        String sql = "INSERT INTO Agri_Jobs (poster_id, service_type, description, budget, status) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, job.getPosterId());
            ps.setString(2, job.getServiceType());
            ps.setString(3, job.getDescription());
            ps.setInt(4, job.getBudget());
            ps.setString(5, job.getStatus());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<AgriJob> getAllJobs() {
        List<AgriJob> jobs = new ArrayList<>();
        String sql = "SELECT * FROM Agri_Jobs ORDER BY job_id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                AgriJob j = new AgriJob();
                j.setJobId(rs.getInt("job_id"));
                j.setPosterId(rs.getInt("poster_id"));
                j.setServiceType(rs.getString("service_type"));
                j.setDescription(rs.getString("description"));
                j.setBudget(rs.getInt("budget"));
                j.setStatus(rs.getString("status"));
                jobs.add(j);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    public List<AgriJob> getJobsByPoster(int posterId) {
        List<AgriJob> jobs = new ArrayList<>();
        String sql = "SELECT * FROM Agri_Jobs WHERE poster_id = ? ORDER BY job_id DESC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, posterId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    AgriJob j = new AgriJob();
                    j.setJobId(rs.getInt("job_id"));
                    j.setPosterId(rs.getInt("poster_id"));
                    j.setServiceType(rs.getString("service_type"));
                    j.setDescription(rs.getString("description"));
                    j.setBudget(rs.getInt("budget"));
                    j.setStatus(rs.getString("status"));
                    jobs.add(j);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return jobs;
    }

    public boolean updateJobStatus(int jobId, String newStatus) {
        String sql = "UPDATE Agri_Jobs SET status = ? WHERE job_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, jobId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
