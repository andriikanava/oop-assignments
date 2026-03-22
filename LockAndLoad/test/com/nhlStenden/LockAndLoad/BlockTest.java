package com.nhlStenden.LockAndLoad;

import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BlockTest {

    @Test
    void putLaptop_shouldPlaceLaptopInFirstLocker() {
        Locker locker1 = new Locker(1);
        Locker locker2 = new Locker(2);
        Locker locker3 = new Locker(3);

        List<Locker> lockerList = new ArrayList<>();
        lockerList.add(locker1);
        lockerList.add(locker2);
        lockerList.add(locker3);

        Block block = new Block(lockerList);

        Laptop laptop = new Laptop("28365JWHEfg", 25000, 50000);

        block.putLaptop(laptop);

        assertSame(laptop, locker1.getLaptop());
        assertNull(locker2.getLaptop());
    }

    @Test
    void putLaptop_shouldPlaceLaptopInFirstFreeLocker() {
        Locker locker1 = new Locker(1);
        Locker locker2 = new Locker(2);
        Locker locker3 = new Locker(3);

        List<Locker> lockerList = new ArrayList<>();
        lockerList.add(locker1);
        lockerList.add(locker2);
        lockerList.add(locker3);

        Block block = new Block(lockerList);

        Laptop laptop1 = new Laptop("28365JWHEfg", 25000, 50000);

        locker1.setLaptop(laptop1);

        Laptop laptop2 = new Laptop("823654ksdfhjakjbg", 25000, 50000);

        block.putLaptop(laptop2);

        assertSame(laptop2, locker2.getLaptop());
        assertNotSame(locker1.getLaptop(), locker2.getLaptop());
        assertNull(locker3.getLaptop());
    }

    @Test
    void getRemaningTimeToCharge() {
        Locker locker1 = new Locker(1);
        Locker locker2 = new Locker(2);
        Locker locker3 = new Locker(3);

        List<Locker> lockerList = new ArrayList<>();
        lockerList.add(locker1);
        lockerList.add(locker2);
        lockerList.add(locker3);

        Block block = new Block(lockerList);

        Laptop laptop1 = new Laptop("28365JWHEfg", 25000, 52200);

        block.putLaptop(laptop1);

        Laptop laptop2 = new Laptop("823654ksdfhjakjbg", 25000, 50000);

        block.putLaptop(laptop2);


        assertEquals(100, block.getRemaningTimeToCharge());
    }
}