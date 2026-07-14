package agroconnect.dao;

import agroconnect.model.CropListing;
import agroconnect.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CropListingDAO {

    public boolean addListing(CropListing listing) {
        String sql = "INSERT INTO Crop_Listings (seller_id, category_name, crop_name, quantity, unit_type, price_per_unit) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, listing.getSellerId());
            ps.setString(2, listing.getCategoryName());
            ps.setString(3, listing.getCropName());
            ps.setInt(4, listing.getQuantity());
            ps.setString(5, listing.getUnitType());
            ps.setInt(6, listing.getPricePerUnit());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<CropListing> getAllListings() {
        List<CropListing> listings = new ArrayList<>();
        String sql = "SELECT * FROM Crop_Listings";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                CropListing c = new CropListing();
                c.setListingId(rs.getInt("listing_id"));
                c.setSellerId(rs.getInt("seller_id"));
                c.setCategoryName(rs.getString("category_name"));
                c.setCropName(rs.getString("crop_name"));
                c.setQuantity(rs.getInt("quantity"));
                c.setUnitType(rs.getString("unit_type"));
                c.setPricePerUnit(rs.getInt("price_per_unit"));
                listings.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listings;
    }

    public List<CropListing> getListingsBySeller(int sellerId) {
        List<CropListing> listings = new ArrayList<>();
        String sql = "SELECT * FROM Crop_Listings WHERE seller_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, sellerId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                CropListing c = new CropListing();
                c.setListingId(rs.getInt("listing_id"));
                c.setSellerId(rs.getInt("seller_id"));
                c.setCategoryName(rs.getString("category_name"));
                c.setCropName(rs.getString("crop_name"));
                c.setQuantity(rs.getInt("quantity"));
                c.setUnitType(rs.getString("unit_type"));
                c.setPricePerUnit(rs.getInt("price_per_unit"));
                listings.add(c);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return listings;
    }

    public boolean deleteListing(int listingId) {
        String sql = "DELETE FROM Crop_Listings WHERE listing_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, listingId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public java.util.List<String> getCategories() {
        java.util.List<String> categories = new java.util.ArrayList<>();
        String sql = "SELECT category_name FROM Crop_Categories ORDER BY category_name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                categories.add(rs.getString("category_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return categories;
    }

    public java.util.List<String> getUnits() {
        java.util.List<String> units = new java.util.ArrayList<>();
        String sql = "SELECT unit_name FROM Valid_Units ORDER BY unit_name";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                units.add(rs.getString("unit_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return units;
    }
}
