package com.dao;

import com.dto.*;

import java.sql.Timestamp;
import java.util.List;

public interface DriverDao {
    List<ConnectorTypeDto> getConnectorTypes();

    int addVehicle(int driverId, String regNumber, String make, String model, double battery, int connectorTypeId);

    List<VehicleDto> getVehicles(int driverId);


    List<ChargerSearchDto> searchChargers(String city, String connectorName);

    List<StationDto> getStationsByCity(String city);

    List<ChargerDetailDto> getChargersByStation(int stationId);

    int reserveCharger(int driverId, int vehicleId, int chargerId, Timestamp start, Timestamp end);

    List<ReservationDto> getReservations(int driverId);

    boolean cancelReservation(int reservationId, int driverId);

    boolean topUpWallet(int driverId, double amount);

    double getWalletBalance(int driverId);

    int startSession(int driverId, int reservationId);

    List<ActiveSessionDto> getActiveSessions(int driverId);

    int endSession(int driverId, int sessionId, double energyKwh, double taxPercent);

    List<InvoiceDto> getInvoices(int driverId);
}
