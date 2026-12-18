package com.repository;

import com.dto.*;
import com.utility.DBConnection;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class DriverRepository {

    // ---------- vehicles ----------

    public List<ConnectorTypeDto> getConnectorTypes() {
        List<ConnectorTypeDto> list = new ArrayList<>();
        String sql = "SELECT connector_type_id, type_name FROM connector_type";

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new ConnectorTypeDto(rs.getInt("connector_type_id"), rs.getString("type_name")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    // calls the stored procedure, returns the new vehicle id or -1
    public int addVehicle(int driverId, String regNumber, String make, String model, double battery, int connectorTypeId) {

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_add_vehicle(?,?,?,?,?,?,?)}")) {

            cs.setInt(1, driverId);
            cs.setString(2, regNumber);
            cs.setString(3, make);
            cs.setString(4, model);
            cs.setDouble(5, battery);
            cs.setInt(6, connectorTypeId);
            cs.registerOutParameter(7, Types.INTEGER);
            cs.execute();
            return cs.getInt(7);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public List<VehicleDto> getVehicles(int driverId) {
        List<VehicleDto> list = new ArrayList<>();
        String sql = "SELECT vehicle_id, reg_number, make, model, battery_capacity_kwh FROM vehicle WHERE driver_id = ?";

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driverId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new VehicleDto(
                        rs.getInt("vehicle_id"),
                        rs.getString("reg_number"),
                        rs.getString("make"),
                        rs.getString("model"),
                        rs.getDouble("battery_capacity_kwh")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    // ---------- search and details ----------

    public List<ChargerSearchDto> searchChargers(String city, String connectorName) {
        List<ChargerSearchDto> list = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_search_chargers(?,?)}")) {

            cs.setString(1, city);
            cs.setString(2, connectorName);
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                list.add(new ChargerSearchDto(
                        rs.getString("station"),
                        rs.getInt("charger_id"),
                        rs.getString("connector"),
                        rs.getDouble("power_rating_kw"),
                        rs.getDouble("price_per_kwh")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public List<StationDto> getStationsByCity(String city) {
        List<StationDto> list = new ArrayList<>();
        String sql = "SELECT station_id, name, address, city, status FROM station WHERE city = ?";

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, city);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new StationDto(
                        rs.getInt("station_id"),
                        rs.getString("name"),
                        rs.getString("address"),
                        rs.getString("city"),
                        rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public List<ChargerDetailDto> getChargersByStation(int stationId) {
        List<ChargerDetailDto> list = new ArrayList<>();
        String sql = """
                SELECT c.charger_id, ct.type_name, c.power_rating_kw, c.price_per_kwh, c.status
                FROM charger c
                JOIN connector_type ct ON ct.connector_type_id = c.connector_type_id
                WHERE c.station_id = ?
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, stationId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new ChargerDetailDto(
                        rs.getInt("charger_id"),
                        rs.getString("type_name"),
                        rs.getDouble("power_rating_kw"),
                        rs.getDouble("price_per_kwh"),
                        rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    // ---------- reservations ----------

    // returns the new reservation id or -1
    public int reserveCharger(int driverId, int vehicleId, int chargerId, Timestamp start, Timestamp end) {

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_reserve_charger(?,?,?,?,?,?)}")) {

            cs.setInt(1, driverId);
            cs.setInt(2, vehicleId);
            cs.setInt(3, chargerId);
            cs.setTimestamp(4, start);
            cs.setTimestamp(5, end);
            cs.registerOutParameter(6, Types.INTEGER);
            cs.execute();
            return cs.getInt(6);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public List<ReservationDto> getReservations(int driverId) {
        List<ReservationDto> list = new ArrayList<>();
        String sql = """
                SELECT r.reservation_id, s.name AS station, r.charger_id, v.reg_number,
                       r.start_time, r.end_time, r.status
                FROM reservation r
                JOIN vehicle v ON v.vehicle_id = r.vehicle_id
                JOIN charger c ON c.charger_id = r.charger_id
                JOIN station s ON s.station_id = c.station_id
                WHERE r.driver_id = ?
                ORDER BY r.start_time DESC
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driverId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new ReservationDto(
                        rs.getInt("reservation_id"),
                        rs.getString("station"),
                        rs.getInt("charger_id"),
                        rs.getString("reg_number"),
                        rs.getTimestamp("start_time").toString(),
                        rs.getTimestamp("end_time").toString(),
                        rs.getString("status")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    public boolean cancelReservation(int reservationId, int driverId) {

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_cancel_reservation(?,?)}")) {

            cs.setInt(1, reservationId);
            cs.setInt(2, driverId);
            cs.execute();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    // ---------- wallet ----------

    public boolean topUpWallet(int driverId, double amount) {

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_topup_wallet(?,?)}")) {

            cs.setInt(1, driverId);
            cs.setDouble(2, amount);
            cs.execute();
            return true;

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return false;
    }

    public double getWalletBalance(int driverId) {
        String sql = "SELECT wallet_balance FROM driver WHERE driver_id = ?";

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driverId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("wallet_balance");
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return 0;
    }

    // ---------- charging sessions and invoices ----------

    // returns the new session id or -1
    public int startSession(int reservationId) {

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_start_session(?,?)}")) {

            cs.setInt(1, reservationId);
            cs.registerOutParameter(2, Types.INTEGER);
            cs.execute();
            return cs.getInt(2);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public List<ActiveSessionDto> getActiveSessions(int driverId) {
        List<ActiveSessionDto> list = new ArrayList<>();
        String sql = """
                SELECT cs.session_id, cs.reservation_id, s.name AS station, r.charger_id, cs.start_time
                FROM charging_session cs
                JOIN reservation r ON r.reservation_id = cs.reservation_id
                JOIN charger c ON c.charger_id = r.charger_id
                JOIN station s ON s.station_id = c.station_id
                WHERE r.driver_id = ? AND cs.status = 'Active'
                """;

        try (Connection con = DBConnection.dbConnect();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, driverId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(new ActiveSessionDto(
                        rs.getInt("session_id"),
                        rs.getInt("reservation_id"),
                        rs.getString("station"),
                        rs.getInt("charger_id"),
                        rs.getTimestamp("start_time").toString()));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }

    // ends the session, creates the invoice and returns the invoice id or -1
    public int endSession(int sessionId, double energyKwh, double taxPercent) {

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_end_session(?,?,?,?)}")) {

            cs.setInt(1, sessionId);
            cs.setDouble(2, energyKwh);
            cs.setDouble(3, taxPercent);
            cs.registerOutParameter(4, Types.INTEGER);
            cs.execute();
            return cs.getInt(4);

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return -1;
    }

    public List<InvoiceDto> getInvoices(int driverId) {
        List<InvoiceDto> list = new ArrayList<>();

        try (Connection con = DBConnection.dbConnect();
             CallableStatement cs = con.prepareCall("{CALL sp_driver_invoices(?)}")) {

            cs.setInt(1, driverId);
            ResultSet rs = cs.executeQuery();
            while (rs.next()) {
                list.add(new InvoiceDto(
                        rs.getInt("invoice_id"),
                        rs.getTimestamp("invoice_date").toString(),
                        rs.getString("station"),
                        rs.getDouble("energy_kwh"),
                        rs.getDouble("amount"),
                        rs.getDouble("tax"),
                        rs.getDouble("total"),
                        rs.getString("payment_status")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        return list;
    }
}
