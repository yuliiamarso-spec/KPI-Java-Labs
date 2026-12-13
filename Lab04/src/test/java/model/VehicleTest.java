package model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class VehicleTest {

    @Test
    void testBus() throws NoAvailableSeatsException{
        Bus bus = new Bus(3);

        Human human = new Human(1);
        Human firefighter = new Firefighter(2);
        Human policeOfficer = new PoliceOfficer(3);

        bus.addPassenger(human);
        bus.addPassenger(firefighter);
        bus.addPassenger(policeOfficer);

        assertEquals(3, bus.getMaxSeats());
        assertEquals(3, bus.getOccupiedSeats());
    }

    @Test
    void testTaxi() throws NoAvailableSeatsException{
        Taxi taxi = new Taxi(3);

        Human human = new Human(1);
        Human firefighter = new Firefighter(2);
        Human policeOfficer = new PoliceOfficer(3);

        taxi.addPassenger(human);
        taxi.addPassenger(firefighter);
        taxi.addPassenger(policeOfficer);

        assertEquals(3, taxi.getMaxSeats());
        assertEquals(3, taxi.getOccupiedSeats());

    }

    @Test
    void testFireTruck() throws NoAvailableSeatsException{
        FireTruck fireTruck = new FireTruck(3);

        Firefighter firefighter1 = new Firefighter(1);
        Firefighter firefighter2 = new Firefighter(2);
        Firefighter firefighter3 = new Firefighter(3);

        fireTruck.addPassenger(firefighter1);
        fireTruck.addPassenger(firefighter2);
        fireTruck.addPassenger(firefighter3);

        assertEquals(3, fireTruck.getMaxSeats());
        assertEquals(3, fireTruck.getOccupiedSeats());

    }

    @Test
    void testPoliceCar() throws NoAvailableSeatsException{
        PoliceCar policeCar = new PoliceCar(3);

        PoliceOfficer policeOfficer1 = new PoliceOfficer(1);
        PoliceOfficer policeOfficer2 = new PoliceOfficer(2);
        PoliceOfficer policeOfficer3 = new PoliceOfficer(3);

        policeCar.addPassenger(policeOfficer1);
        policeCar.addPassenger(policeOfficer2);
        policeCar.addPassenger(policeOfficer3);

        assertEquals(3, policeCar.getMaxSeats());
        assertEquals(3, policeCar.getOccupiedSeats());

    }

    @Test
    void testRemovePassenger() throws NoAvailableSeatsException, PassengerNotFoundException{
        Bus bus = new Bus(3);

        Human human = new Human(1);
        Human firefighter = new Firefighter(2);

        bus.addPassenger(human);
        bus.addPassenger(firefighter);

        assertEquals(2, bus.getOccupiedSeats());

        bus.removePassenger(firefighter);

        assertEquals(1, bus.getOccupiedSeats());

        assertFalse(bus.containsPassenger(firefighter));

    }

    @Test
    void testNoAvailableSeats() throws NoAvailableSeatsException{
        Bus bus = new Bus(1);

        Human human = new Human(1);
        Human firefighter = new Firefighter(2);

        bus.addPassenger(human);

        assertThrows(NoAvailableSeatsException.class, () -> bus.addPassenger(firefighter));
        assertEquals(1, bus.getOccupiedSeats());
    }

    @Test
    void testPassengerNotFound() throws NoAvailableSeatsException {
        Bus bus = new Bus(3);

        Human human = new Human(1);
        Human firefighter = new Firefighter(2);

        bus.addPassenger(human);

        assertThrows(PassengerNotFoundException.class, () -> bus.removePassenger(firefighter));
        assertEquals(1, bus.getOccupiedSeats());
    }
}
