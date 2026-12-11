package com.niccher.p2p_copier_app;

import com.niccher.p2p_copier_app.utils.Konstants;
import org.junit.Test;

import static org.junit.Assert.*;

public class ExampleUnitTest {
    @Test
    public void defaultBackendConstantsAreValid() {
        assertTrue(Konstants.DEFAULT_BACKEND_URL.startsWith("https://"));
        assertEquals("443", Konstants.DEFAULT_BACKEND_PORT);
        assertEquals("http://10.0.2.2", Konstants.EMULATOR_BACKEND_URL);
        assertEquals("80", Konstants.EMULATOR_BACKEND_PORT);
    }
}
