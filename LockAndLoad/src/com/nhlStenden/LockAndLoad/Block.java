package com.nhlStenden.LockAndLoad;

import java.util.ArrayList;
import java.util.List;

public class Block
{
    private List<Locker> lockers;

    public Block(List<Locker> lockers)
    {
        this.lockers = lockers;
    }

    public List<Locker> getLockers()
    {
        return lockers;
    }

    public void setLockers(List<Locker> lockers)
    {
        this.lockers = lockers;
    }

    public List<Locker> getFreeLockers()
    {
        List<Locker> freeLockers = new ArrayList<>();
        for (Locker locker : this.getLockers())
        {
            if (locker.getLaptop() == null)
            {
                freeLockers.add(locker);
            }
        }
        return freeLockers;
    }

    public Locker getLockerWithMostChargedLaptop()
    {
        float mostCharged = 0;
        Laptop mostChargedLaptop = null;
        Locker LockerWithMostChargedLaptop = null;
        for (Locker locker : this.getLockers())
        {
            float laptopCharge = locker.getLaptop().getCurrentChargePercentage();
            if (laptopCharge < mostCharged)
            {
                mostCharged = laptopCharge;
                mostChargedLaptop = locker.getLaptop();
                LockerWithMostChargedLaptop = locker;
            }
            else if (laptopCharge == mostCharged)
            {
                assert mostChargedLaptop != null;
                if (locker.getLaptop().getCurrentBatteryCharge() > mostChargedLaptop.getCurrentBatteryCharge())
                {
                    mostChargedLaptop = locker.getLaptop();
                    LockerWithMostChargedLaptop = locker;
                }
            }
        }

        return LockerWithMostChargedLaptop;
    }

    public Locker getFirstAvalibleLocker()
    {
        List<Locker> freeLockers = this.getFreeLockers();
        if (freeLockers.isEmpty())
        {
            return this.getLockerWithMostChargedLaptop();
        }
        return freeLockers.get(0);
    }

    public void putLaptop(Laptop laptop)
    {
       this.getFirstAvalibleLocker().setLaptop(laptop);
    }

    public int getRemaningTimeToCharge()
    {
        int totalRemamingToCharge = 0;
        for (Locker locker : this.lockers)
        {
            if (locker.getLaptop() != null)
            {
                totalRemamingToCharge += locker.getLaptop().getRemamingMAh();
            }
        }

        return (int) totalRemamingToCharge / 522;
    }
}
