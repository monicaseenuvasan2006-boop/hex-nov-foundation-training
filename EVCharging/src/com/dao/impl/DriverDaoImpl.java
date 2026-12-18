package com.dao.impl;

import com.dao.DriverDao;
import com.dto.*;
import com.repository.DriverRepository;

import java.sql.Timestamp;
import java.util.List;

public class DriverDaoImpl implements DriverDao {

    DriverRepository driverRepository = new DriverRepository();

    @Override
    public List<ConnectorTypeDto> getConnectorTypes() {
        return driverRepository.getConnectorTypes();
    }

    @Override
    public int addVehicle(int driverId, String regNumber, String make, String model, double battery, int connectorTypeId) {
        if (battery <= 0) {
            System.out.println("Battery capacity must be greater than zero");
            return -1;
        }
        return driverRepository.addVehicle(driverId, regNumber, make, model, battery, connectorTypeId);
    }

    @Override
    public List<VehicleDto> getVehicles(int driverId) {
        return driverRepository.getVehicles(driverId);
    }

    @Override
    public List<ChargerSearchDto> searchChargers(String city, String connectorName) {
        return driverRepository.searchChargers(city, connectorName);
    }

    @Override
    public List<StationDto> getStationsByCity(String city) {
        return driverRepository.getStationsByCity(city);
    }

    @Override
    public List<ChargerDetailDto> getChargersByStation(int stationId) {
        return driverRepository.getChargersByStation(stationId);
    }

    @Override
    public int reserveCharger(int driverId, int vehicleId, int chargerId, Timestamp start, Timestamp end) {
        return driverRepository.reserveCharger(driverId, vehicleId, chargerId, start, end);
    }

    @Override
    public List<ReservationDto> getReservations(int driverId) {
        return driverRepository.getReservations(driverId);
    }

    @Override
    public boolean cancelReservation(int reservationId, int driverId) {
        return driverRepository.cancelReservation(reservationId, driverId);
    }

    @Override
    public boolean topUpWallet(int driverId, double amount) {
        return driverRepository.topUpWallet(driverId, amount);
    }

    @Override
    public double getWalletBalance(int driverId) {
        return driverRepository.getWalletBalance(driverId);
    }

    @Override
    public int startSession(int driverId, int reservationId) {
        // business check: the reservation must be this driver's and must be Booked
        List<ReservationDto> list = driverRepository.getReservations(driverId);
        boolean found = false;
        for (ReservationDto r : list) {
            if (r.reservationId() == reservationId && r.status().equals("Booked")) {
                found = true;
            }
        }
        if (!found) {
            System.out.println("You have no Booked reservation with this id");
            return -1;
        }
        return driverRepository.startSession(reservationId);
    }

    @Override
    public List<ActiveSessionDto> getActiveSessions(int driverId) {
        return driverRepository.getActiveSessions(driverId);
    }

    @Override
    public int endSession(int driverId, int sessionId, double energyKwh, double taxPercent) {
        // business check: the session must be this driver's and must be Active
        List<ActiveSessionDto> list = driverRepository.getActiveSessions(driverId);
        boolean found = false;
        for (ActiveSessionDto s : list) {
            if (s.sessionId() == sessionId) {
                found = true;
            }
        }
        if (!found) {
            System.out.println("You have no active session with this id");
            return -1;
        }
        return driverRepository.endSession(sessionId, energyKwh, taxPercent);
    }

    @Override
    public List<InvoiceDto> getInvoices(int driverId) {
        return driverRepository.getInvoices(driverId);
    }
}
