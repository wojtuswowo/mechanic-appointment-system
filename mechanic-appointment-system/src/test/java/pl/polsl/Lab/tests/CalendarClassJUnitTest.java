package pl.polsl.Lab.tests;

import java.time.LocalDateTime;
import java.util.stream.Stream;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import pl.polsl.Lab.model.*;

/**
 * Unit tests for the Calendar model.
 * Covers all public non-accessor, non-mutator methods.
 *
 * @author Wojciech
 * @version 1.0
 */
public class CalendarClassJUnitTest {

    private Calendar calendar;

    @BeforeEach
    void setUp() {
        calendar = new Calendar();
    }

    // -----------------------------------------------------------
    // addCustomer(Customer...)
    // -----------------------------------------------------------

    // Test poprawnego dodania dwóch klientów
    @Test
    void testAddCustomer_OK() throws Exception {
        Customer c1 = new Customer("Adam", "Nowak", 1, 123);
        Customer c2 = new Customer("Ewa", "Kowalska", 2, 456);

        calendar.addCustomer(c1, c2);

        assertEquals(2, calendar.getCustomers().size());
        assertTrue(calendar.getCustomers().contains(c1));
        assertTrue(calendar.getCustomers().contains(c2));
    }

    // Test dodania pojedynczego klienta przez varargs
    @Test
    void testAddCustomer_VarargsSingleArgument() throws Exception {
        Customer c1 = new Customer("Adam", "Nowak", 1, 123);

        calendar.addCustomer(c1);

        assertEquals(1, calendar.getCustomers().size());
        assertTrue(calendar.getCustomers().contains(c1));
    }

    // Test pustego wywołania varargs – brak zmian w kolekcji
    @Test
    void testAddCustomer_EmptyVarargs_ShouldDoNothing() {
        assertDoesNotThrow(() -> calendar.addCustomer());
        assertEquals(0, calendar.getCustomers().size());
    }

    // Test próby dodania klienta z istniejącym ID
    @Test
    void testAddCustomer_DuplicateIdInExistingList_ShouldThrow() throws Exception {
        Customer c1 = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(c1);

        Customer c2 = new Customer("Ewa", "Nowak", 1, 999);

        assertThrows(DuplicateCustomerIdException.class,
                () -> calendar.addCustomer(c2));
    }

    // Test próby dodania wielu klientów, gdzie co najmniej dwóch ma ten sam ID
    @Test
    void testAddCustomer_DuplicateIdInVarargsList_ShouldThrow() throws Exception {
        Customer c1 = new Customer("Adam", "Nowak", 10, 123);
        // Klient z tym samym ID (10) co c1
        Customer c2 = new Customer("Ewa", "Kowalska", 10, 456); 
        Customer c3 = new Customer("Piotr", "Znak", 20, 789);

        // Oczekujemy wyjątku, gdy próbujemy dodać c1, c2 (duplikat), c3
        assertThrows(DuplicateCustomerIdException.class,
                () -> calendar.addCustomer(c1, c2, c3));

        // Sprawdzenie, że żaden klient nie został dodany (atomowość operacji)
        assertEquals(0, calendar.getCustomers().size());
    }

    // -----------------------------------------------------------
    // addVehicle(Vehicle)
    // -----------------------------------------------------------

    // Test wykrywania duplikatów tablic rejestracyjnych
    @ParameterizedTest
    @ValueSource(strings = { "SG 11111", "SG 11111 ", " SG 11111", "\tSG 11111" })
    void testAddVehicle_DuplicateNumberPlate_ShouldThrow(String plateVariant) throws Exception {
        Customer c = new Customer("Adam", "Nowak", 1, 123);
        Vehicle v1 = new Vehicle("SG 11111", "Model", 2020, "Brand", c);
        Vehicle v2 = new Vehicle(plateVariant.trim(), "Model", 2020, "Brand", c);

        calendar.addCustomer(c);
        calendar.addVehicle(v1);

        assertThrows(DuplicateVehicleNumberPlateException.class,
                () -> calendar.addVehicle(v2));
    }

    // Test poprawnego dodania pojazdu
    @Test
    void testAddVehicle_OK() throws Exception {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(owner);

        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", owner);

        calendar.addVehicle(v);

        assertEquals(1, calendar.getVehicles().size());
        assertTrue(calendar.getVehicles().contains(v));
    }

    // Test próby dodania pojazdu z duplikującą się tablicą
    @Test
    void testAddVehicle_DuplicatePlate_ShouldThrow() throws Exception {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(owner);

        Vehicle v1 = new Vehicle("SK123", "C4", 2010, "Citroen", owner);
        Vehicle v2 = new Vehicle("SK123", "C5", 2015, "Citroen", owner);

        calendar.addVehicle(v1);

        assertThrows(DuplicateVehicleNumberPlateException.class,
                () -> calendar.addVehicle(v2));
    }

    // -----------------------------------------------------------
    // addAppointment(Appointment)
    // -----------------------------------------------------------

    // Test poprawnego dodania wizyty
    @Test
    void testAddAppointment_OK() {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", owner);

        Appointment a = new Appointment(v,
                LocalDateTime.of(2025, 1, 1, 10, 0),
                "Test", "Desc");

        calendar.addAppointment(a);

        assertEquals(1, calendar.getAppointments().size());
        assertEquals(a, calendar.getAppointments().get(0));
    }

    // -----------------------------------------------------------
    // getCustomerById
    // -----------------------------------------------------------

    // Test nieistniejących ID klientów
    @ParameterizedTest
    @ValueSource(ints = { 5, 999, 123 })
    void testGetCustomerById_InvalidIds_ShouldReturnNull(int id) {
        assertNull(calendar.getCustomerById(id));
    }

    // Test poprawnego wyszukania klienta po ID
    @Test
    void testGetCustomerById_Found() throws Exception {
        Customer c1 = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(c1);

        Customer result = calendar.getCustomerById(1);

        assertNotNull(result);
        assertEquals(c1, result);
    }

    // Test braku klienta w systemie
    @Test
    void testGetCustomerById_NotFound() {
        assertNull(calendar.getCustomerById(999));
    }

    // -----------------------------------------------------------
    // getVehicleByNumberPlate
    // -----------------------------------------------------------

    // Test błędnych wartości tablic rejestracyjnych
    @ParameterizedTest
    @ValueSource(strings = { "", "   ", "UNKNOWN", "SK-0000", "SG123123" })
    void testGetVehicleByNumberPlate_InvalidValues_ShouldReturnNull(String input) {
        assertNull(calendar.getVehicleByNumberPlate(input));
    }

    // Test przekazania null jako numeru rejestracyjnego
    @Test
    void testGetVehicleByNumberPlate_Null_ShouldReturnNull() {
        assertNull(calendar.getVehicleByNumberPlate(null));
    }

    // Test poprawnego wyszukania pojazdu
    @Test
    void testGetVehicleByNumberPlate_Found() throws Exception {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(owner);

        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", owner);
        calendar.addVehicle(v);

        Vehicle result = calendar.getVehicleByNumberPlate("SK123");

        assertNotNull(result);
        assertEquals(v, result);
    }

    // Test braku pojazdu w systemie
    @Test
    void testGetVehicleByNumberPlate_NotFound() {
        assertNull(calendar.getVehicleByNumberPlate("XX000"));
    }

    // -----------------------------------------------------------
    // deleteCustomerById
    // -----------------------------------------------------------

    // Test próby usuwania klienta null lub nieznanego
    @ParameterizedTest
    @NullSource
    @MethodSource("provideCustomersForDeletion")
    void testDeleteCustomerById_InvalidOrUnrelatedCustomers(Customer c) {
        boolean deleted = calendar.deleteCustomerById(c);
        assertFalse(deleted);
    }

    private static Stream<Customer> provideCustomersForDeletion() {
        return Stream.of(
                new Customer("John", "Doe", 500, 123321123),
                new Customer("Anna", "Smith", 501, 987987987)
        );
    }

    // Test poprawnego usunięcia klienta
    @Test
    void testDeleteCustomerById_OK() throws Exception {
        Customer c1 = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(c1);

        boolean result = calendar.deleteCustomerById(c1);
        assertTrue(result);
        assertEquals(0, calendar.getCustomers().size());
    }

    // Test braku możliwości usunięcia klienta posiadającego pojazd
    @Test
    void testDeleteCustomerById_HasVehicle_ShouldFail() throws Exception {
        Customer c1 = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(c1);

        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", c1);
        calendar.getVehicles().add(v);

        boolean result = calendar.deleteCustomerById(c1);

        assertFalse(result);
        assertEquals(1, calendar.getCustomers().size());
    }

    // -----------------------------------------------------------
    // deleteVehicleByNumberPlate
    // -----------------------------------------------------------

    // Test próby usunięcia pojazdu null lub nieistniejącego
    @ParameterizedTest
    @NullSource
    @MethodSource("provideVehiclesForDeletionTest")
    void testDeleteVehicleByNumberPlate_WithVariousValues(Vehicle v) {
        boolean removed = calendar.deleteVehicleByNumberPlate(v);
        assertFalse(removed);
    }

    private static Stream<Vehicle> provideVehiclesForDeletionTest() {
        return Stream.of(
                new Vehicle("XX 00000", "ModelX", 2000, "BrandX",
                        new Customer("A", "B", 100, 111)),
                new Vehicle("NOT_EXISTS", "Y", 2001, "BrandY",
                        new Customer("C", "D", 101, 222))
        );
    }

    // Test poprawnego usunięcia pojazdu
    @Test
    void testDeleteVehicleByNumberPlate_OK() throws Exception {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        calendar.addCustomer(owner);

        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", owner);
        calendar.addVehicle(v);

        boolean result = calendar.deleteVehicleByNumberPlate(v);

        assertTrue(result);
        assertEquals(0, calendar.getVehicles().size());
    }

    // Test braku możliwości usunięcia pojazdu z przypisaną wizytą
    @Test
    void testDeleteVehicleByNumberPlate_HasAppointment_ShouldFail() {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", owner);

        Appointment a = new Appointment(v,
                LocalDateTime.of(2025, 1, 1, 10, 0),
                "Test", "Desc");

        calendar.getVehicles().add(v);
        calendar.getAppointments().add(a);

        boolean result = calendar.deleteVehicleByNumberPlate(v);

        assertFalse(result);
        assertEquals(1, calendar.getVehicles().size());
    }

    // -----------------------------------------------------------
    // deleteAppointment
    // -----------------------------------------------------------

    // Test poprawnego usunięcia wizyty
    @Test
    void testDeleteAppointment_OK() {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", owner);

        Appointment a = new Appointment(v,
                LocalDateTime.of(2025, 1, 1, 10, 0),
                "Test", "Desc");

        calendar.addAppointment(a);

        boolean result = calendar.deleteAppointment(a);

        assertTrue(result);
        assertEquals(0, calendar.getAppointments().size());
    }

    // Test usunięcia nieistniejącej wizyty
    @Test
    void testDeleteAppointment_NotFound() {
        Appointment a = new Appointment(
                null,
                LocalDateTime.now(),
                "x", "y"
        );

        assertFalse(calendar.deleteAppointment(a));
    }

    // Test usuwania wizyty null
    @Test
    void testDeleteAppointment_Null_ShouldReturnFalse() {
        assertFalse(calendar.deleteAppointment(null));
    }

    // -----------------------------------------------------------
    // buildAppointmentSummary
    // -----------------------------------------------------------

    // Test poprawnego budowania podsumowania wizyty
    @Test
    void testBuildAppointmentSummary() {
        Customer owner = new Customer("Adam", "Nowak", 1, 123);
        Vehicle v = new Vehicle("SK123", "C4", 2010, "Citroen", owner);

        Appointment a = new Appointment(
                v,
                LocalDateTime.of(2025, 1, 1, 10, 0),
                "Naprawa",
                "Opis"
        );

        AppointmentSummary sum = calendar.buildAppointmentSummary(a);

        assertEquals("SK123", sum.vehicleNumberPlate());
        assertEquals("Citroen", sum.vehicleBrand());
        assertEquals("C4", sum.vehicleModel());
        assertEquals("Adam Nowak", sum.ownerFullName());
        assertEquals("Naprawa", sum.title());
        assertEquals("Opis", sum.description());
    }
}
