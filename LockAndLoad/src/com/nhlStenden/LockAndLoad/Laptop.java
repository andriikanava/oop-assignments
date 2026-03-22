package com.nhlStenden.LockAndLoad;

public class Laptop
{
    private String serial;
    private int currentBatteryCharge;
    private int maximumBatteryCharge;

    public Laptop(String serial, int currentBatteryCharge, int maximumBatteryCharge)
    {
        this.serial = serial;
        this.currentBatteryCharge = currentBatteryCharge;
        this.maximumBatteryCharge = maximumBatteryCharge;
    }

    public String getSerial()
    {
        return serial;
    }

    public void setSerial(String serial)
    {
        this.serial = serial;
    }

    public int getCurrentBatteryCharge()
    {
        return currentBatteryCharge;
    }

    public void setCurrentBatteryCharge(int currentBatteryCharge)
    {
        this.currentBatteryCharge = currentBatteryCharge;
    }

    public int getMaximumBatteryCharge()
    {
        return maximumBatteryCharge;
    }

    public void setMaximumBatteryCharge(int maximumBatteryCharge)
    {

        this.maximumBatteryCharge = maximumBatteryCharge;
    }

    public float getCurrentChargePercentage()
    {
        if (this.getMaximumBatteryCharge() > 0)
        {
            return (float) this.getCurrentBatteryCharge() / this.getMaximumBatteryCharge();
        }
        else
        {
            throw new ArithmeticException("Division by zero");
        }
    }

    public int getRemamingMAh()
    {
        return this.getMaximumBatteryCharge() - this.getCurrentBatteryCharge();
    }

}
