package com.nhlStenden.gamingPC;

public class GraphicsCard
{
    private int usedSlots;
    private float maxFrequency;
    private float maxVideoMemory;

    public GraphicsCard(int maxFrequency, int maxVideoMemory)
    {
        this.maxFrequency = maxFrequency;
        this.maxVideoMemory = maxVideoMemory;
        this.usedSlots = 3;
    }

    public int getUsedSlots()
    {
        return usedSlots;
    }

    public void setUsedSlots(int usedSlots)
    {
        this.usedSlots = usedSlots;
    }

    public float getMaxFrequency()
    {
        return maxFrequency;
    }

    public void setMaxFrequency(int maxFrequency)
    {
        this.maxFrequency = maxFrequency;
    }

    public float getMaxVideoMemory()
    {
        return maxVideoMemory;
    }

    public void setMaxVideoMemory(int maxVideoMemory)
    {
        this.maxVideoMemory = maxVideoMemory;
    }
}
