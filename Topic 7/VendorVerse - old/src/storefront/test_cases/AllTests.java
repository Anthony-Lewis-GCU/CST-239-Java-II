package storefront.test_cases;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

/**
 * JUnit 5 Test Suite for running all storefront test cases.
 * 
 * Includes:
 * - CombatGearTest
 * - InventoryManagementTest
 * - NetworkTest
 * - ShoppingCartTest
 */
@Suite
@SelectClasses({
        CombatGearTest.class,
        InventoryManagementTest.class,
        NetworkTest.class,
        ShoppingCartTest.class
})
public class AllTests {
    // This class remains empty.
    // It only serves as a container to run all tests in the suite.
}