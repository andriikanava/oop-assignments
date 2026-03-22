package com.nhlStenden.LockAndLoad;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LaptopTest {

    @Test
    void getCurrentChargePercentage() {
        Laptop laptop = new Laptop("jguwef82376", 100, 10000);

        assertEquals(1, laptop.getCurrentChargePercentage());
    }

    @Test
    void getRemamingMAh() {
    }
}