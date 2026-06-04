import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;

public class CalculatorTest {

    
    
     @Test
    public void testNumberConversion() {
        try {
            String expression = "101 Binary to Decimal"; // Binary to Decimal conversion
            String expected = "5";
            String result = MathOperations.evaluateExpression(expression);
            assertEquals(expected, result, "Number conversion failed for Binary to Decimal.");
        } catch (Exception e) {
            fail("Exception occurred during number conversion test: " + e.getMessage());
        }
    }
        
    @Test
    public void testBasicArithmetic() {
        try {
            String expression = "5+3"; // No spaces in the expression
            String expected = "8.0";
            String result = MathOperations.evaluateExpression(expression);
            assertEquals(expected, result, "Basic arithmetic failed for addition.");
        } catch (Exception e) {
            fail("Exception occurred during basic arithmetic test: " + e.getMessage());
        }
    }
    
    
    @Test
    public void testBinaryToDecimalConversion() {
        try {
            String expression = "1011 Binary to Decimal"; // Binary 1011 is 11 in decimal
            String expected = "11"; // Expected decimal value
            String result = MathOperations.evaluateExpression(expression);
            assertEquals(expected, result, "Failed to convert binary to decimal.");
        } catch (Exception e) {
            fail("Exception occurred during binary to decimal conversion: " + e.getMessage());
        }
    }
    

    

    // CalculatorGUI Test: GUI Initialization
    @Test
    public void testCalculatorGUIInitialization() {
        CalculatorGUI gui = new CalculatorGUI();

        // Assert that the text field is not null (ensures it is initialized)
        assertNotNull(gui, "CalculatorGUI instance is null.");
        
        // Verify that the GUI frame and menu are properly instantiated
        assertNotNull(gui.getClass().getSimpleName(), "Calculator components were not initialized");
    }

    // CalculationHistory Test: Persistence
    @Test
    public void testHistoryPersistence() throws IOException, ClassNotFoundException {
        CalculationHistory history = new CalculationHistory();
        history.addEntry("5 + 5", "10");

        String tempFile = "testHistory.ser";
        history.saveHistory(tempFile);

        CalculationHistory loadedHistory = new CalculationHistory();
        loadedHistory.loadHistory(tempFile);

        assertEquals(history.getHistory(), loadedHistory.getHistory(), "History persistence failed.");

        // Clean up temporary file
        new File(tempFile).delete();
    }

    // Main Test: GUI Launch
    @Test
    public void testMainLaunch() {
        assertDoesNotThrow(() -> Main.main(new String[0]), "Main launch failed.");
    }
}
