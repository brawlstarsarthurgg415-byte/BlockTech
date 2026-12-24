package com.blocktech.client;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MaintenancePartStateTest {
    @Test
    void clampsPersistedValuesToSupportedRanges() {
        assertEquals(new MaintenancePartState(0, 0), new MaintenancePartState(-20, -2));
        assertEquals(new MaintenancePartState(100, 5), new MaintenancePartState(120, 9));
    }

    @Test
    void wearCannotMakeConditionNegative() {
        assertEquals(0, new MaintenancePartState(3, 2).wear(10).condition());
    }

    @Test
    void repairRestoresConditionWithoutResettingUpgrade() {
        assertEquals(new MaintenancePartState(100, 3),
            new MaintenancePartState(37, 3).repair());
    }

    @Test
    void upgradeStopsAtLevelFiveAndDoesNotChangeCondition() {
        assertEquals(new MaintenancePartState(72, 4),
            new MaintenancePartState(72, 3).upgrade());
        assertEquals(new MaintenancePartState(72, 5),
            new MaintenancePartState(72, 5).upgrade());
    }

    @Test
    void brokenPartCannotBeUpgradedButCanBeRepaired() {
        MaintenancePartState broken = new MaintenancePartState(0, 2);
        assertFalse(broken.canUpgrade());
        assertTrue(broken.needsRepair());
    }
}
