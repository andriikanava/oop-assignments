package com.nhlStenden.LockAndLoad;

public class Locker
{
    private int number;
    private Laptop laptop;

    public Locker(int number)
    {
        this.number = number;
        this.laptop = null;
    }

    public int getNumber()
    {
        return number;
    }

    public void setNumber(int number)
    {
        this.number = number;
    }

    public Laptop getLaptop()
    {
        return laptop;
    }

    public void setLaptop(Laptop laptop)
    {
        this.laptop = laptop;
    }

    public void removeLaptop()
    {
        this.laptop = null;
    }
}
