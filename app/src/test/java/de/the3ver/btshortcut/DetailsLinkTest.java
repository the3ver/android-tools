package de.the3ver.btshortcut;

import static de.the3ver.btshortcut.DetailsLink.Outcome.*;
import static org.junit.Assert.*;

import org.junit.Test;

public class DetailsLinkTest {

    private static final String EXAMPLE = "00:11:22:AA:BB:CC";

    @Test
    public void acceptsUppercaseMacAddress() {
        assertTrue(DetailsLink.isValidAddress(EXAMPLE));
    }

    @Test
    public void rejectsMalformedAddresses() {
        assertFalse(DetailsLink.isValidAddress(null));
        assertFalse(DetailsLink.isValidAddress(""));
        assertFalse(DetailsLink.isValidAddress("00:11:22:aa:bb:cc"));
        assertFalse(DetailsLink.isValidAddress("00:11:22:AA:BB"));
        assertFalse(DetailsLink.isValidAddress("00-11-22-AA-BB-CC"));
    }

    @Test
    public void shortcutIdIsStablePerDevice() {
        assertEquals("bt-" + EXAMPLE, DetailsLink.shortcutId(EXAMPLE));
    }

    @Test
    public void opensDetailsWhenEverythingIsReady() {
        assertEquals(OPEN_DETAILS, DetailsLink.decide(EXAMPLE, true, true, true));
    }

    @Test
    public void invalidAddressWinsOverEverythingElse() {
        assertEquals(INVALID_ADDRESS, DetailsLink.decide("kaputt", false, false, false));
    }

    @Test
    public void missingPermissionIsReportedBeforeBluetoothState() {
        assertEquals(NO_PERMISSION, DetailsLink.decide(EXAMPLE, false, false, false));
    }

    @Test
    public void bluetoothOffIsReportedBeforePairing() {
        assertEquals(BLUETOOTH_OFF, DetailsLink.decide(EXAMPLE, true, false, false));
    }

    @Test
    public void unpairedDeviceIsReported() {
        assertEquals(NOT_PAIRED, DetailsLink.decide(EXAMPLE, true, true, false));
    }
}
