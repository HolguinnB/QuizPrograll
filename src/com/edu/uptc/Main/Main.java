package com.edu.uptc.Main;

import com.edu.uptc.Enums.Enums.RoomStatus;
import com.edu.uptc.Enums.Enums.RoomType;
import com.edu.uptc.Model.Employee;
import com.edu.uptc.Model.HotelRoom;
import com.edu.uptc.Model.RoomReservation;
import com.edu.uptc.persistence.EmployeePersistence;
import com.edu.uptc.persistence.HotelRoomPersistence;
import com.edu.uptc.persistence.RoomReservationPersistence;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static EmployeePersistence employeePersistence = new EmployeePersistence();
    private static HotelRoomPersistence hotelRoomPersistence = new HotelRoomPersistence();
    private static RoomReservationPersistence reservationPersistence = new RoomReservationPersistence();
    private static String loggedInEmployee;
    
    public static void main(String[] args) {
        initializeData();
        showLoginMenu();
    }
    
    private static void initializeData() {
        // Crear algunos empleados por defecto si no existen
        if (employeePersistence.findAll().isEmpty()) {
            employeePersistence.save(new com.edu.uptc.Model.Employee("admin", "1234"));
            employeePersistence.save(new com.edu.uptc.Model.Employee("jose", "1234"));
            employeePersistence.save(new com.edu.uptc.Model.Employee("brayan","3355"));
        }
    }
    
    private static void showLoginMenu() {
        System.out.println("=== SISTEMA DE GESTIÓN HOTELERA ===");
        System.out.print("Usuario: ");
        String username = scanner.nextLine();
        System.out.print("Contraseña: ");
        String password = scanner.nextLine();
        
        if (employeePersistence.validateCredentials(username, password)) {
            loggedInEmployee = username;
            System.out.println("¡Bienvenido " + username + "!");
            showMainMenu();
        } else {
            System.out.println("Credenciales incorrectas. Intente nuevamente.");
            showLoginMenu();
        }
    }
    
    private static void showMainMenu() {
        while (true) {
            System.out.println("\n=== MENÚ PRINCIPAL ===");
            System.out.println("1. Gestión de Habitaciones");
            System.out.println("2. Gestión de Reservas");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            
            int option = scanner.nextInt();
            scanner.nextLine(); // Limpiar buffer
            
            switch (option) {
                case 1:
                    showRoomManagementMenu();
                    break;
                case 2:
                    showReservationManagementMenu();
                    break;
                case 3:
                    System.out.println("¡Hasta pronto!");
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    private static void showRoomManagementMenu() {
        while (true) {
            System.out.println("\n=== GESTIÓN DE HABITACIONES ===");
            System.out.println("1. Crear Habitación");
            System.out.println("2. Ver Habitaciones");
            System.out.println("3. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");
            
            int option = scanner.nextInt();
            scanner.nextLine();
            
            switch (option) {
                case 1:
                    createRoom();
                    break;
                case 2:
                    showRooms();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    private static void showReservationManagementMenu() {
        while (true) {
            System.out.println("\n=== GESTIÓN DE RESERVAS ===");
            System.out.println("1. Crear Reserva");
            System.out.println("2. Ver Reservas");
            System.out.println("3. Actualizar Fecha de Salida");
            System.out.println("4. Cancelar Reserva");
            System.out.println("5. Volver al Menú Principal");
            System.out.print("Seleccione una opción: ");
            
            int option = scanner.nextInt();
            scanner.nextLine();
            
            switch (option) {
                case 1:
                    createReservation();
                    break;
                case 2:
                    showReservations();
                    break;
                case 3:
                    updateDepartureDate();
                    break;
                case 4:
                    cancelReservation();
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
    
    private static void createRoom() {
        System.out.println("\n=== CREAR HABITACIÓN ===");
        System.out.print("Número de habitación: ");
        String roomNumber = scanner.nextLine();
        
        System.out.println("Tipo de habitación:");
        System.out.println("1. Simple");
        System.out.println("2. Doble");
        System.out.println("3. Suite");
        System.out.print("Seleccione: ");
        int typeOption = scanner.nextInt();
        scanner.nextLine();
        
        RoomType roomType;
        switch (typeOption) {
            case 1: roomType = RoomType.SIMPLE_ROOM; break;
            case 2: roomType = RoomType.DOUBLE_ROOM; break;
            case 3: roomType = RoomType.SUITE_ROOM; break;
            default: 
                System.out.println("Opción inválida, se asignará Simple.");
                roomType = RoomType.SIMPLE_ROOM;
        }
        
        HotelRoom room = new HotelRoom(roomNumber, roomType, RoomStatus.AVAILABLE, loggedInEmployee);
        hotelRoomPersistence.save(room);
        System.out.println("Habitación creada exitosamente.");
    }
    
    private static void showRooms() {
        System.out.println("\n=== LISTA DE HABITACIONES ===");
        List<HotelRoom> rooms = hotelRoomPersistence.findAll();
        if (rooms.isEmpty()) {
            System.out.println("No hay habitaciones registradas.");
        } else {
            for (HotelRoom room : rooms) {
                System.out.println("Número: " + room.getRoomNumber() + 
                                 ", Tipo: " + room.getTypeOfRoom() + 
                                 ", Estado: " + room.getStatus() + 
                                 ", Empleado: " + room.getEmployeeName());
            }
        }
    }
    
    private static void createReservation() {
        System.out.println("\n=== CREAR RESERVA ===");
        
        // Mostrar habitaciones disponibles
        List<HotelRoom> availableRooms = hotelRoomPersistence.findAll().stream()
                .filter(room -> room.getStatus() == RoomStatus.AVAILABLE)
                .toList();
        
        if (availableRooms.isEmpty()) {
            System.out.println("No hay habitaciones disponibles.");
            return;
        }
        
        System.out.println("Habitaciones disponibles:");
        for (HotelRoom room : availableRooms) {
            System.out.println("Número: " + room.getRoomNumber() + ", Tipo: " + room.getTypeOfRoom());
        }
        
        System.out.print("Número de habitación a reservar: ");
        String roomNumber = scanner.nextLine();
        
        HotelRoom room = hotelRoomPersistence.findByRoomNumber(roomNumber);
        if (room == null || room.getStatus() != RoomStatus.AVAILABLE) {
            System.out.println("Habitación no disponible o no existe.");
            return;
        }
        
        System.out.print("Código de reserva: ");
        String reservationCode = scanner.nextLine();
        
        System.out.print("Nombre del cliente: ");
        String customerName = scanner.nextLine();
        
        System.out.print("Fecha de entrada (YYYY-MM-DD): ");
        String entryDateStr = scanner.nextLine();
        LocalDate entryDate = LocalDate.parse(entryDateStr);
        
        RoomReservation reservation = new RoomReservation(reservationCode, entryDate, null, customerName, roomNumber);
        reservationPersistence.save(reservation);
        
        // Actualizar estado de la habitación a ocupada
        room.setStatus(RoomStatus.BUSY);
        hotelRoomPersistence.update(room);
        
        System.out.println("Reserva creada exitosamente.");
    }
    
    private static void showReservations() {
        System.out.println("\n=== LISTA DE RESERVAS ===");
        List<RoomReservation> reservations = reservationPersistence.findAll().stream()
                .filter(RoomReservation::isActive)
                .toList();
        
        if (reservations.isEmpty()) {
            System.out.println("No hay reservas activas.");
        } else {
            for (RoomReservation reservation : reservations) {
                System.out.println("Código: " + reservation.getReservationCode() + 
                                 ", Cliente: " + reservation.getCustomerName() + 
                                 ", Habitación: " + reservation.getRoomNumber() + 
                                 ", Entrada: " + reservation.getEntryDate() + 
                                 ", Salida: " + (reservation.getDepartureDate() != null ? reservation.getDepartureDate() : "No definida"));
            }
        }
    }
    
    private static void updateDepartureDate() {
        System.out.println("\n=== ACTUALIZAR FECHA DE SALIDA ===");
        System.out.print("Código de reserva: ");
        String reservationCode = scanner.nextLine();
        
        RoomReservation reservation = reservationPersistence.findByReservationCode(reservationCode);
        if (reservation == null || !reservation.isActive()) {
            System.out.println("Reserva no encontrada o cancelada.");
            return;
        }
        
        System.out.print("Nueva fecha de salida (YYYY-MM-DD): ");
        String departureDateStr = scanner.nextLine();
        LocalDate departureDate = LocalDate.parse(departureDateStr);
        
        reservation.setDepartureDate(departureDate);
        reservationPersistence.update(reservation);
        
        System.out.println("Fecha de salida actualizada exitosamente.");
    }
    
    private static void cancelReservation() {
        System.out.println("\n=== CANCELAR RESERVA ===");
        System.out.print("Código de reserva a cancelar: ");
        String reservationCode = scanner.nextLine();
        
        RoomReservation reservation = reservationPersistence.findByReservationCode(reservationCode);
        if (reservation == null) {
            System.out.println("Reserva no encontrada.");
            return;
        }
        
        // Liberar la habitación
        HotelRoom room = hotelRoomPersistence.findByRoomNumber(reservation.getRoomNumber());
        if (room != null) {
            room.setStatus(RoomStatus.AVAILABLE);
            hotelRoomPersistence.update(room);
        }
        
        // Cancelación lógica
        reservationPersistence.logicalDelete(reservationCode);
        System.out.println("Reserva cancelada exitosamente.");
    }
}