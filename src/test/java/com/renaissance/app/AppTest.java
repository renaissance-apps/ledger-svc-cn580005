package com.renaissance.app;

import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class AppTest {
    @Test
    void infoNamesTheService() {
        assertTrue(App.info().contains("ledger-svc-cn580005"));
    }
}
