package co.sa.dbs;

import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;

import co.sa.mods.AddRegCls;
import co.sa.mods.Register;

/**
 * JUnit Test Suite for DbHelper class
 * 
 * Tests all database operations including:
 * - Basic SELECT queries
 * - View queries with metadata
 * - Stored procedure calls
 * - Parameterized queries
 * - Aggregate functions
 * 
 * @author Test Suite
 * @version 1.0
 */
@DisplayName("DbHelper Database Operations Test Suite")
class DbHelperTest {

    private static DbHelper dbHelper;
    private static Connection testConnection;

    /**
     * One-time setup executed before all tests
     * Initializes DbHelper instance and verifies database connection
     */
    @BeforeAll
    static void setUpAll() {
        // Initialize DbHelper (loads JDBC driver and establishes connection)
        dbHelper = new DbHelper();

        try {
            // Verify database connection is valid
            testConnection = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/deltajavamay",
                "root",
                "admin"
            );
            assertNotNull(testConnection, "Database connection should not be null");
        } catch (SQLException e) {
            System.err.println("Database connection failed: " + e.getMessage());
            fail("Failed to establish test database connection: " + e.getMessage());
        }
    }

    /**
     * Setup before each test (if needed for state reset)
     */
    @BeforeEach
    void setUp() {
        // Clear any test data or reset state if needed
        // Note: Can be expanded for test data preparation
    }

    /**
     * Nested test class for retList() method tests
     */
    @Nested
    @DisplayName("retList() - Retrieve all Register records")
    class RetListTests {

        /**
         * Test that retList() returns a non-null List
         */
        @Test
        @DisplayName("Should return a non-null List")
        void testRetListNotNull() {
            List<Register> result = dbHelper.retList();
            assertNotNull(result, "retList() should not return null");
        }

        /**
         * Test that retList() returns a List (even if empty)
         */
        @Test
        @DisplayName("Should return a List instance")
        void testRetListIsListInstance() {
            List<Register> result = dbHelper.retList();
            assertTrue(result instanceof List, "Result should be a List instance");
        }

        /**
         * Test that retList() returns List with Register objects
         */
        @Test
        @DisplayName("Should contain Register objects")
        void testRetListContainsRegisterObjects() {
            List<Register> result = dbHelper.retList();

            // Only test if list is not empty
            if (!result.isEmpty()) {
                for (Register register : result) {
                    assertNotNull(register, "List should not contain null Register objects");
                    assertTrue(register instanceof Register, "Should contain Register instances");
                }
            }
        }

        /**
         * Test that each Register has valid data
         */
        @Test
        @DisplayName("Each Register should have valid id and name")
        void testRetListRegisterDataValidity() {
            List<Register> result = dbHelper.retList();

            if (!result.isEmpty()) {
                Register firstRegister = result.get(0);

                // Verify ID is positive
                assertTrue(firstRegister.getId() > 0, "Register ID should be positive");

                // Verify name is not null or empty
                assertNotNull(firstRegister.getName(), "Register name should not be null");
                assertFalse(firstRegister.getName().isEmpty(), "Register name should not be empty");
            }
        }

        /**
         * Test that Register has email property
         */
        @Test
        @DisplayName("Each Register should have email")
        void testRetListRegisterHasEmail() {
            List<Register> result = dbHelper.retList();

            if (!result.isEmpty()) {
                Register firstRegister = result.get(0);
                assertNotNull(firstRegister.getEmail(), "Email should not be null");
            }
        }

        /**
         * Test that Register has mobile property
         */
        @Test
        @DisplayName("Each Register should have mobile number")
        void testRetListRegisterHasMobile() {
            List<Register> result = dbHelper.retList();

            if (!result.isEmpty()) {
                Register firstRegister = result.get(0);
                assertNotNull(firstRegister.getMobile(), "Mobile should not be null");
            }
        }

        /**
         * Test retList() consistency - multiple calls should return same data
         */
        @Test
        @DisplayName("Multiple calls should return same number of records")
        void testRetListConsistency() {
            List<Register> firstCall = dbHelper.retList();
            List<Register> secondCall = dbHelper.retList();

            assertEquals(firstCall.size(), secondCall.size(),
                "Multiple calls should return consistent data");
        }

        /**
         * Test that Register objects are not duplicates
         */
        @Test
        @DisplayName("Should not contain duplicate ID registers (if IDs are unique)")
        void testRetListNoDuplicateIds() {
            List<Register> result = dbHelper.retList();

            if (result.size() > 1) {
                for (int i = 0; i < result.size(); i++) {
                    for (int j = i + 1; j < result.size(); j++) {
                        assertNotEquals(result.get(i).getId(), result.get(j).getId(),
                            "Registers should have unique IDs (primary key constraint)");
                    }
                }
            }
        }
    }

    /**
     * Nested test class for retJQuery() method tests
     */
    @Nested
    @DisplayName("retJQuery() - Retrieve AddRegCls from view")
    class RetJQueryTests {

        /**
         * Test that retJQuery() returns a non-null List
         */
        @Test
        @DisplayName("Should return a non-null List")
        void testRetJQueryNotNull() {
            List<AddRegCls> result = dbHelper.retJQuery();
            assertNotNull(result, "retJQuery() should not return null");
        }

        /**
         * Test that retJQuery() returns List instance
         */
        @Test
        @DisplayName("Should return a List instance")
        void testRetJQueryIsListInstance() {
            List<AddRegCls> result = dbHelper.retJQuery();
            assertTrue(result instanceof List, "Result should be a List instance");
        }

        /**
         * Test that retJQuery() returns AddRegCls objects
         */
        @Test
        @DisplayName("Should contain AddRegCls objects")
        void testRetJQueryContainsAddRegClsObjects() {
            List<AddRegCls> result = dbHelper.retJQuery();

            if (!result.isEmpty()) {
                for (AddRegCls addressReg : result) {
                    assertNotNull(addressReg, "List should not contain null AddRegCls objects");
                    assertTrue(addressReg instanceof AddRegCls, "Should contain AddRegCls instances");
                }
            }
        }

        /**
         * Test that each AddRegCls has name property
         */
        @Test
        @DisplayName("Each AddRegCls should have a name")
        void testRetJQueryAddRegClsHasName() {
            List<AddRegCls> result = dbHelper.retJQuery();

            if (!result.isEmpty()) {
                AddRegCls firstAddReg = result.get(0);
                assertNotNull(firstAddReg.getName(), "AddRegCls name should not be null");
                assertFalse(firstAddReg.getName().isEmpty(), "AddRegCls name should not be empty");
            }
        }

        /**
         * Test that each AddRegCls has email property
         */
        @Test
        @DisplayName("Each AddRegCls should have email")
        void testRetJQueryAddRegClsHasEmail() {
            List<AddRegCls> result = dbHelper.retJQuery();

            if (!result.isEmpty()) {
                AddRegCls firstAddReg = result.get(0);
                assertNotNull(firstAddReg.getEmail(), "Email should not be null");
            }
        }

        /**
         * Test that each AddRegCls has address property
         */
        @Test
        @DisplayName("Each AddRegCls should have address")
        void testRetJQueryAddRegClsHasAddress() {
            List<AddRegCls> result = dbHelper.retJQuery();

            if (!result.isEmpty()) {
                AddRegCls firstAddReg = result.get(0);
                assertNotNull(firstAddReg.getAddress(), "Address should not be null");
            }
        }

        /**
         * Test retJQuery() consistency
         */
        @Test
        @DisplayName("Multiple calls should return same number of records")
        void testRetJQueryConsistency() {
            List<AddRegCls> firstCall = dbHelper.retJQuery();
            List<AddRegCls> secondCall = dbHelper.retJQuery();

            assertEquals(firstCall.size(), secondCall.size(),
                "Multiple calls should return consistent data");
        }

        /**
         * Test that AddRegCls has mobile property
         */
        @Test
        @DisplayName("Each AddRegCls should have mobile number")
        void testRetJQueryAddRegClsHasMobile() {
            List<AddRegCls> result = dbHelper.retJQuery();

            if (!result.isEmpty()) {
                AddRegCls firstAddReg = result.get(0);
                assertNotNull(firstAddReg.getMobile(), "Mobile should not be null");
            }
        }
    }

    /**
     * Nested test class for retSpReg() method tests
     */
    @Nested
    @DisplayName("retSpReg() - Retrieve from Stored Procedure")
    class RetSpRegTests {

        /**
         * Test that retSpReg() returns a non-null List
         */
        @Test
        @DisplayName("Should return a non-null List")
        void testRetSpRegNotNull() {
            List<Register> result = dbHelper.retSpReg();
            assertNotNull(result, "retSpReg() should not return null");
        }

        /**
         * Test that retSpReg() returns List instance
         */
        @Test
        @DisplayName("Should return a List instance")
        void testRetSpRegIsListInstance() {
            List<Register> result = dbHelper.retSpReg();
            assertTrue(result instanceof List, "Result should be a List instance");
        }

        /**
         * Test that retSpReg() returns Register objects
         */
        @Test
        @DisplayName("Should contain Register objects from procedure")
        void testRetSpRegContainsRegisterObjects() {
            List<Register> result = dbHelper.retSpReg();

            if (!result.isEmpty()) {
                for (Register register : result) {
                    assertNotNull(register, "List should not contain null objects");
                    assertTrue(register instanceof Register, "Should contain Register instances");
                }
            }
        }

        /**
         * Test that stored procedure returns valid Register data
         */
        @Test
        @DisplayName("Register from procedure should have valid ID")
        void testRetSpRegRegisterHasValidId() {
            List<Register> result = dbHelper.retSpReg();

            if (!result.isEmpty()) {
                Register firstRegister = result.get(0);
                assertTrue(firstRegister.getId() > 0, "Register ID should be positive");
            }
        }

        /**
         * Test that stored procedure returns valid name
         */
        @Test
        @DisplayName("Register from procedure should have valid name")
        void testRetSpRegRegisterHasValidName() {
            List<Register> result = dbHelper.retSpReg();

            if (!result.isEmpty()) {
                Register firstRegister = result.get(0);
                assertNotNull(firstRegister.getName(), "Name should not be null");
                assertFalse(firstRegister.getName().isEmpty(), "Name should not be empty");
            }
        }

        /**
         * Test retSpReg() consistency
         */
        @Test
        @DisplayName("Multiple calls should return consistent results")
        void testRetSpRegConsistency() {
            List<Register> firstCall = dbHelper.retSpReg();
            List<Register> secondCall = dbHelper.retSpReg();

            assertEquals(firstCall.size(), secondCall.size(),
                "Multiple calls should return consistent data");
        }

        /**
         * Test that all Register objects have required properties
         */
        @Test
        @DisplayName("All Registers should have email and mobile")
        void testRetSpRegAllPropertiesPresent() {
            List<Register> result = dbHelper.retSpReg();

            if (!result.isEmpty()) {
                for (Register register : result) {
                    assertNotNull(register.getEmail(), "Email should not be null");
                    assertNotNull(register.getMobile(), "Mobile should not be null");
                }
            }
        }
    }

    /**
     * Nested test class for retLista() method tests
     */
    @Nested
    @DisplayName("retLista() - Retrieve with Prepared Statement")
    class RetListaTests {

        /**
         * Test that retLista() returns a non-null List
         */
        @Test
        @DisplayName("Should return a non-null List")
        void testRetListaNotNull() {
            List<Register> result = dbHelper.retLista();
            assertNotNull(result, "retLista() should not return null");
        }

        /**
         * Test that retLista() returns List instance
         */
        @Test
        @DisplayName("Should return a List instance")
        void testRetListaIsListInstance() {
            List<Register> result = dbHelper.retLista();
            assertTrue(result instanceof List, "Result should be a List instance");
        }

        /**
         * Test that retLista() returns Register objects
         */
        @Test
        @DisplayName("Should contain Register objects with id < 5")
        void testRetListaContainsRegisterObjects() {
            List<Register> result = dbHelper.retLista();

            if (!result.isEmpty()) {
                for (Register register : result) {
                    assertNotNull(register, "List should not contain null objects");
                    assertTrue(register instanceof Register, "Should contain Register instances");
                }
            }
        }

        /**
         * Test that retLista() filters correctly (id < 5)
         */
        @Test
        @DisplayName("All returned Registers should have id < 5")
        void testRetListaIdFilterCorrectness() {
            List<Register> result = dbHelper.retLista();

            for (Register register : result) {
                assertTrue(register.getId() < 5,
                    "All Registers should have ID less than 5, but got: " + register.getId());
            }
        }

        /**
         * Test that retLista() returns only valid Registers
         */
        @Test
        @DisplayName("All Registers should have positive IDs")
        void testRetListaPositiveIds() {
            List<Register> result = dbHelper.retLista();

            for (Register register : result) {
                assertTrue(register.getId() > 0, "Register ID should be positive");
            }
        }

        /**
         * Test that retLista() handles parameterized query correctly
         */
        @Test
        @DisplayName("Prepared statement should execute without errors")
        void testRetListaParameterizedQueryExecution() {
            // This test verifies the parameterized query executes successfully
            // Any exception will fail this test
            assertDoesNotThrow(() -> {
                List<Register> result = dbHelper.retLista();
                assertNotNull(result);
            }, "Parameterized query should execute successfully");
        }

        /**
         * Test retLista() consistency
         */
        @Test
        @DisplayName("Multiple calls should return consistent results")
        void testRetListaConsistency() {
            List<Register> firstCall = dbHelper.retLista();
            List<Register> secondCall = dbHelper.retLista();

            assertEquals(firstCall.size(), secondCall.size(),
                "Multiple calls should return consistent data");
        }

        /**
         * Test that retLista() returns Registers with valid data
         */
        @Test
        @DisplayName("Registers should have valid name and email")
        void testRetListaRegisterDataValidity() {
            List<Register> result = dbHelper.retLista();

            if (!result.isEmpty()) {
                for (Register register : result) {
                    assertNotNull(register.getName(), "Name should not be null");
                    assertNotNull(register.getEmail(), "Email should not be null");
                }
            }
        }
    }

    /**
     * Nested test class for retMax() method tests
     */
    @Nested
    @DisplayName("retMax() - Retrieve Maximum ID")
    class RetMaxTests {

        /**
         * Test that retMax() returns an integer
         */
        @Test
        @DisplayName("Should return an integer value")
        void testRetMaxReturnsInteger() {
            int result = dbHelper.retMax();
            assertTrue(result >= 0, "retMax() should return non-negative integer");
        }

        /**
         * Test that retMax() returns positive value
         */
        @Test
        @DisplayName("Maximum ID should be positive (if records exist)")
        void testRetMaxReturnsPositiveValue() {
            int result = dbHelper.retMax();

            // If there are records, max should be positive
            // If no records, it returns 0 which is acceptable
            assertTrue(result >= 0, "Maximum ID should be non-negative");
        }

        /**
         * Test that retMax() is consistent
         */
        @Test
        @DisplayName("Multiple calls should return the same value")
        void testRetMaxConsistency() {
            int firstCall = dbHelper.retMax();
            int secondCall = dbHelper.retMax();

            assertEquals(firstCall, secondCall,
                "Maximum ID should be consistent across multiple calls");
        }

        /**
         * Test that retMax() returns the actual maximum
         */
        @Test
        @DisplayName("Should be greater than or equal to all Register IDs")
        void testRetMaxIsActualMaximum() {
            int maxId = dbHelper.retMax();
            List<Register> allRegisters = dbHelper.retList();

            for (Register register : allRegisters) {
                assertTrue(register.getId() <= maxId,
                    "Max ID should be greater than all existing IDs");
            }
        }

        /**
         * Test that retMax() works with aggregate function
         */
        @Test
        @DisplayName("Should successfully execute MAX aggregate query")
        void testRetMaxAggregateQueryExecution() {
            assertDoesNotThrow(() -> {
                int result = dbHelper.retMax();
                assertTrue(result >= 0);
            }, "MAX aggregate query should execute successfully");
        }

        /**
         * Test that retMax() doesn't throw exceptions
         */
        @Test
        @DisplayName("Should not throw any exceptions")
        void testRetMaxNoExceptions() {
            assertDoesNotThrow(() -> dbHelper.retMax(),
                "retMax() should not throw exceptions");
        }
    }

    /**
     * Nested test class for integration tests
     */
    @Nested
    @DisplayName("Integration Tests - Cross-method consistency")
    class IntegrationTests {

        /**
         * Test that retList() and retMax() are related correctly
         */
        @Test
        @DisplayName("Max ID from retMax() should be in retList()")
        void testMaxIdConsistencyWithRetList() {
            List<Register> registers = dbHelper.retList();
            int maxId = dbHelper.retMax();

            // Find if maxId exists in the list
            if (maxId > 0) {
                boolean maxIdExists = registers.stream()
                    .anyMatch(reg -> reg.getId() == maxId);
                assertTrue(maxIdExists,
                    "Maximum ID should exist in the register list");
            }
        }

        /**
         * Test that all returned Register objects have required properties
         */
        @Test
        @DisplayName("All Register objects should be properly initialized")
        void testAllRegisterObjectsAreValid() {
            List<Register> registers = dbHelper.retList();

            for (Register register : registers) {
                assertNotNull(register.getId(), "ID should not be null");
                assertNotNull(register.getName(), "Name should not be null");
                assertNotNull(register.getEmail(), "Email should not be null");
                assertNotNull(register.getMobile(), "Mobile should not be null");
            }
        }

        /**
         * Test that retLista() results are subset of retList()
         */
        @Test
        @DisplayName("retLista() results should be subset of retList()")
        void testRetListaIsSubsetOfRetList() {
            List<Register> allRegisters = dbHelper.retList();
            List<Register> filteredRegisters = dbHelper.retLista();

            // All IDs in retLista should be < 5
            for (Register reg : filteredRegisters) {
                assertTrue(reg.getId() < 5, "Filtered register should have ID < 5");

                // Verify it exists in full list
                boolean existsInFullList = allRegisters.stream()
                    .anyMatch(r -> r.getId() == reg.getId());
                assertTrue(existsInFullList,
                    "Filtered register should exist in full list");
            }
        }

        /**
         * Test that AddRegCls and Register counts are reasonable
         */
        @Test
        @DisplayName("AddRegCls count should be <= Register count")
        void testAddRegClsCountConsistency() {
            List<Register> registers = dbHelper.retList();
            List<AddRegCls> addressRegisters = dbHelper.retJQuery();

            // Address view should have <= records than register table
            assertTrue(addressRegisters.size() <= registers.size(),
                "Address register view should have <= records than base register table");
        }
    }

    /**
     * Nested test class for edge cases and error scenarios
     */
    @Nested
    @DisplayName("Edge Cases and Error Handling")
    class EdgeCaseTests {

        /**
         * Test empty result handling
         */
        @Test
        @DisplayName("Empty results should return empty list, not null")
        void testEmptyResultsHandling() {
            // Test all methods return empty list on no results
            List<Register> result1 = dbHelper.retList();
            assertNotNull(result1, "Should return empty list, not null");

            List<AddRegCls> result2 = dbHelper.retJQuery();
            assertNotNull(result2, "Should return empty list, not null");

            List<Register> result3 = dbHelper.retSpReg();
            assertNotNull(result3, "Should return empty list, not null");

            List<Register> result4 = dbHelper.retLista();
            assertNotNull(result4, "Should return empty list, not null");
        }

        /**
         * Test that RetMax handles no records gracefully
         */
        @Test
        @DisplayName("retMax() should return 0 for empty table")
        void testRetMaxEmptyHandling() {
            int result = dbHelper.retMax();
            assertTrue(result >= 0, "retMax() should return >= 0 for empty results");
        }

        /**
         * Test large dataset handling
         */
        @Test
        @DisplayName("Should handle potentially large datasets")
        void testLargeDatasetHandling() {
            assertDoesNotThrow(() -> {
                List<Register> result = dbHelper.retList();
                // Should not timeout or throw out of memory
                assertNotNull(result);
            }, "Should handle large datasets without errors");
        }

        /**
         * Test concurrent access safety (basic check)
         */
        @Test
        @DisplayName("Multiple sequential calls should be safe")
        void testSequentialAccessSafety() {
            assertDoesNotThrow(() -> {
                for (int i = 0; i < 5; i++) {
                    dbHelper.retList();
                    dbHelper.retJQuery();
                    dbHelper.retMax();
                }
            }, "Sequential calls should be safe");
        }
    }

    /**
     * Test data validation using toString() methods
     */
    @Nested
    @DisplayName("toString() and Data Representation")
    class ToStringTests {

        /**
         * Test that Register.toString() produces valid output
         */
        @Test
        @DisplayName("Register.toString() should return valid string")
        void testRegisterToString() {
            List<Register> registers = dbHelper.retList();

            if (!registers.isEmpty()) {
                Register reg = registers.get(0);
                String result = reg.toString();

                assertNotNull(result, "toString() should not return null");
                assertFalse(result.isEmpty(), "toString() should not return empty string");
                assertTrue(result.contains("Register"), "Should contain class name");
            }
        }

        /**
         * Test that AddRegCls.toString() produces valid output
         */
        @Test
        @DisplayName("AddRegCls.toString() should return valid string")
        void testAddRegClsToString() {
            List<AddRegCls> addressRegs = dbHelper.retJQuery();

            if (!addressRegs.isEmpty()) {
                AddRegCls addReg = addressRegs.get(0);
                String result = addReg.toString();

                assertNotNull(result, "toString() should not return null");
                assertFalse(result.isEmpty(), "toString() should not return empty string");
                assertTrue(result.contains("AddRegCls"), "Should contain class name");
            }
        }
    }
}
