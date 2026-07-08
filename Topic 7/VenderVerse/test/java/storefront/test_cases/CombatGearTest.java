package storefront.test_cases;

import org.junit.jupiter.api.Test;
import storefront.products.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for CombatGear and its derived classes.
 */
public class CombatGearTest {

    @Test
    void testCombatGearCreation() {
        CombatGear sword = new Sword("Excalibur", "Legendary Sword", 100, 5, 50);
        assertEquals("Excalibur", sword.getName());
        assertEquals(100, sword.getPrice());
        assertEquals(5, sword.getStoreQuantity());
        assertTrue(sword instanceof Sword, "Object should be an instance of Sword");
    }

    @Test
    void testWeaponAttackPower() {
        Sword sword = new Sword("Blade", "Sharp", 50, 3, 20);
        assertEquals(20, sword.getAttackPower());
        sword.setAttackPower(25);
        assertEquals(25, sword.getAttackPower());
    }

    @Test
    void testArmorDefensePower() {
        Shield shield = new Shield("Iron Shield", "Strong", 40, 2, 15);
        assertEquals(15, shield.getDefensePower());
        shield.setDefensePower(18);
        assertEquals(18, shield.getDefensePower());
    }

    @Test
    void testHealthAttributes() {
        Health potion = new Health("Potion", "Heals HP", 10, 10, 50, 25);
        assertEquals(50, potion.getHealthPoints());
        assertEquals(25, potion.getRecoverySpeed());

        potion.setHealthPoints(60);
        potion.setRecoverySpeed(50);

        assertEquals(60, potion.getHealthPoints());
        assertEquals(50, potion.getRecoverySpeed());
    }

    @Test
    void testToStringContainsKeyInfo() {
        Sword sword = new Sword("Sword", "Sharp", 10, 1, 5);
        String str = sword.toString();
        assertTrue(str.contains("Sword"));
        assertTrue(str.contains("Sharp"));
        assertTrue(str.contains("Attack Power"));
        assertTrue(str.contains("Durability"));
    }

    @Test
    void testArmorToStringContainsKeyInfo() {
        Helmet helmet = new Helmet("Steel Helmet", "Protects head", 30, 1, 10);
        String str = helmet.toString();
        assertTrue(str.contains("Steel Helmet"));
        assertTrue(str.contains("Protects head"));
        assertTrue(str.contains("Defense Power"));
        assertTrue(str.contains("Durability"));
    }

    @Test
    void testHealthToStringContainsKeyInfo() {
        Health potion = new Health("Super Potion", "Heals a lot", 20, 5, 100, 50);
        String str = potion.toString();
        assertTrue(str.contains("Super Potion"));
        assertTrue(str.contains("Heals a lot"));
        assertTrue(str.contains("Health Points"));
        assertTrue(str.contains("Recovery Speed"));
    }
}