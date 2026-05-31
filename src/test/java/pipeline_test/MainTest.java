package pipeline_test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @org.junit.jupiter.api.Test
    void addNumbers() {
        String expected = "12";
        String actual = Main.addNumbers(5, 7);
        assertEquals(expected, actual);
    }
}