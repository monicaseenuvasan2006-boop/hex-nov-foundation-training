package com.controller;

import com.dao.DriverDao;
import com.dao.impl.DriverDaoImpl;
import com.dto.*;

import java.sql.Timestamp;
import java.util.List;
import java.util.Scanner;

public class DriverController {
    Scanner sc = new Scanner(System.in);
    DriverDao driverDao = new DriverDaoImpl();
    private static final double TAX_Percent=18;

    public void dashboard(long userId, String username) {
        int driverId = (int) userId;   // for a driver, driver_id is the same as user_id

        while (true) {
            System.out.println("--------------Driver Dashboard (" + username + ")-----------");
            System.out.println("1 to register a vehicle");
            System.out.println("2 to view my vehicles");
            System.out.println("3 to search available chargers");
            System.out.println("4 to view station and charger details");
            System.out.println("5 to reserve a charging slot");
            System.out.println("6 to view my reservations");
            System.out.println("7 to cancel a reservation");
            System.out.println("8 to wallet top-up and balance");
            System.out.println("9 to start charging session");
            System.out.println("10 to end charging session and get invoice");
            System.out.println("11 to view my invoices");
            System.out.println("0 to logout");
            System.out.println("------------------------------------------");

            try {
                int input = Integer.parseInt(sc.nextLine());
                if (input == 0) break;

                switch (input) {
                    case 1 -> {
                        List<ConnectorTypeDto> types = driverDao.getConnectorTypes();
                        types.forEach(System.out::println);

                        System.out.println("Enter registration number:");
                        String regNumber = sc.nextLine();
                        System.out.println("Enter make:");
                        String make = sc.nextLine();
                        System.out.println("Enter model:");
                        String model = sc.nextLine();
                        System.out.println("Enter battery capacity in kWh:");
                        double battery = Double.parseDouble(sc.nextLine());
                        System.out.println("Enter connector type id from the list above:");
                        int connectorTypeId = Integer.parseInt(sc.nextLine());

                        int vehicleId = driverDao.addVehicle(driverId, regNumber, make, model, battery, connectorTypeId);
                        if (vehicleId != -1) {
                            System.out.println("Vehicle registered, vehicle id = " + vehicleId);
                        }
                    }
                    case 2 -> {
                        List<VehicleDto> list = driverDao.getVehicles(driverId);
                        if (list.isEmpty()) {
                            System.out.println("No vehicles found.");
                        } else {
                            list.forEach(System.out::println);
                        }
                    }
                    case 3 -> {
                        System.out.println("Enter city:");
                        String city = sc.nextLine();
                        System.out.println("Enter connector type name (example CCS2):");
                        String connector = sc.nextLine();

                        List<ChargerSearchDto> list = driverDao.searchChargers(city, connector);
                        if (list.isEmpty()) {
                            System.out.println("No available chargers found.");
                        } else {
                            list.forEach(System.out::println);
                        }
                    }
                    case 4 -> {
                        System.out.println("Enter city:");
                        String city = sc.nextLine();
                        List<StationDto> stations = driverDao.getStationsByCity(city);
                        if (stations.isEmpty()) {
                            System.out.println("No stations found.");
                        } else {
                            stations.forEach(System.out::println);
                            System.out.println("Enter station id to see its chargers:");
                            int stationId = Integer.parseInt(sc.nextLine());
                            List<ChargerDetailDto> chargers = driverDao.getChargersByStation(stationId);
                            if (chargers.isEmpty()) {
                                System.out.println("No chargers found.");
                            } else {
                                chargers.forEach(System.out::println);
                            }
                        }
                    }
                    case 5 -> {
                        driverDao.getVehicles(driverId).forEach(System.out::println);
                        System.out.println("Enter vehicle id:");
                        int vehicleId = Integer.parseInt(sc.nextLine());
                        System.out.println("Enter charger id:");
                        int chargerId = Integer.parseInt(sc.nextLine());
                        System.out.println("Enter start time (yyyy-MM-dd HH:mm:ss) example 2026-12-20 10:00:00:");
                        Timestamp start = Timestamp.valueOf(sc.nextLine());
                        System.out.println("Enter end time (yyyy-MM-dd HH:mm:ss):");
                        Timestamp end = Timestamp.valueOf(sc.nextLine());

                        int reservationId = driverDao.reserveCharger(driverId, vehicleId, chargerId, start, end);
                        if (reservationId != -1) {
                            System.out.println("Slot reserved, reservation id = " + reservationId);
                        }
                    }
                    case 6 -> {
                        List<ReservationDto> list = driverDao.getReservations(driverId);
                        if (list.isEmpty()) {
                            System.out.println("No reservations found.");
                        } else {
                            list.forEach(System.out::println);
                        }
                    }
                    case 7 -> {
                        driverDao.getReservations(driverId).forEach(System.out::println);
                        System.out.println("Enter reservation id to cancel:");
                        int reservationId = Integer.parseInt(sc.nextLine());
                        if (driverDao.cancelReservation(reservationId, driverId)) {
                            System.out.println("Reservation cancelled");
                        }
                    }
                    case 8 -> {
                        System.out.println("Wallet balance = " + driverDao.getWalletBalance(driverId));
                        System.out.println("Enter amount to add (0 to skip):");
                        double amount = Double.parseDouble(sc.nextLine());
                        if (amount > 0) {
                            if (driverDao.topUpWallet(driverId, amount)) {
                                System.out.println("Top-up success, new balance = " + driverDao.getWalletBalance(driverId));
                            }
                        }
                    }
                    case 9 -> {
                        driverDao.getReservations(driverId).forEach(System.out::println);
                        System.out.println("Enter reservation id to start charging:");
                        int reservationId = Integer.parseInt(sc.nextLine());
                        int sessionId = driverDao.startSession(driverId, reservationId);
                        if (sessionId != -1) {
                            System.out.println("Charging started, session id = " + sessionId);
                        }
                    }
                    case 10 -> {
                        List<ActiveSessionDto> sessions = driverDao.getActiveSessions(driverId);
                        if (sessions.isEmpty()) {
                            System.out.println("No active charging session.");
                        } else {
                            sessions.forEach(System.out::println);
                            System.out.println("Enter session id to end:");
                            int sessionId = Integer.parseInt(sc.nextLine());
                            System.out.println("Enter energy delivered in kWh:");
                            double energy = Double.parseDouble(sc.nextLine());


                            int invoiceId = driverDao.endSession(driverId, sessionId, energy,TAX_Percent);
                            if (invoiceId != -1) {
                                System.out.println("Charging ended, invoice id = " + invoiceId);
                                // show the new invoice
                                for (InvoiceDto invoice : driverDao.getInvoices(driverId)) {
                                    if (invoice.invoiceId() == invoiceId) {
                                        System.out.println(invoice);
                                    }
                                }
                            }
                        }
                    }
                    case 11 -> {
                        List<InvoiceDto> list = driverDao.getInvoices(driverId);
                        if (list.isEmpty()) {
                            System.out.println("No invoices found.");
                        } else {
                            list.forEach(System.out::println);
                        }
                    }
                    default -> System.out.println("Invalid input");
                }
            } catch (IllegalArgumentException e) {
                // NumberFormatException and a wrong date format both come here
                System.out.println("Invalid input, please enter the value in the correct format");
            }
        }
    }
}
