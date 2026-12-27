package ru.uniprint;

import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PrintServiceTest {
    private PrintService service;

    @BeforeEach
    void setUp() {
        service = new PrintService();
        service.clearHistory();
    }

    @Test
    void blackAndWhiteForStaff() {
        assertAmount(50.0, service.submit("BW", 10, "STAFF", false, false));
    }

    @Test
    void blackAndWhiteForStudent() {
        assertAmount(45.0, service.submit("BW", 10, "STUDENT", false, false));
    }

    @Test
    void colorWithDelivery() {
        assertAmount(350.0, service.submit("COLOR", 10, "STAFF", false, true));
    }

    @Test
    void colorForStaff() {
        assertAmount(150, service.submit("COLOR", 10, "STAFF", false, false));
    }

    @Test
    void urgentColorForStudent() {
        assertAmount(235, service.submit("COLOR", 10, "STUDENT", true, false));
    }

    @ParameterizedTest
    @CsvSource({"1, 4.5", "500, 2250"})
    void pageLimits(int pages, double expected) {
        assertAmount(expected, service.submit("BW", pages, "STUDENT", false, false));
    }

    @ParameterizedTest
    @CsvSource({"STAFF, 450", "STUDENT, 435"})
    void bothExtras(String customer, double expected) {
        assertAmount(expected, service.submit("COLOR", 10, customer, true, true));
    }

    @ParameterizedTest
    @CsvSource({
            "BW, 0, STAFF",
            "BW, -10, STAFF",
            "BW, 501, STAFF",
            "PHOTO, 10, STAFF",
            "BW, 10, OTHER",
            ", 10, STAFF",
            "BW, 10,"
    })
    void rejectsInvalid(String type, int pages, String customer) {
        assertAll(
                () -> assertThrows(IllegalArgumentException.class,
                        () -> service.submit(type, pages, customer, false, false)),
                () -> assertTrue(PrintService.history.isEmpty(), PrintService.history::toString)
        );
    }

    @Test
    void independentHistory() {
        service.submit("BW", 10, "STAFF", false, false);
        new PrintService().clearHistory();
        assertEquals(1, PrintService.history.size());
    }

    @Test
    void saveFailure() {
        List<String> original = PrintService.history;
        try {
            PrintService.history = List.of();
            assertThrows(UnsupportedOperationException.class,
                    () -> service.submit("BW", 10, "STAFF", false, false));
        } finally {
            PrintService.history = original;
        }
    }

    private void assertAmount(double expected, String result) {
        assertTrue(result.startsWith("OK:"));
        assertEquals(expected, Double.parseDouble(result.substring(3)), 0.000001);
    }
}
