package com.nhlStenden.gamingPC;

public class SoundCard
{
    private int usedSlots;
    private int channelsAmount;

    public SoundCard(int channelsAmount)
    {
        this.channelsAmount = channelsAmount;
        this.channelsAmount = 1;
    }

    public int getUsedSlots()
    {
        return usedSlots;
    }

    public void setUsedSlots(int usedSlots)
    {
        this.usedSlots = usedSlots;
    }

    public int getChannelsAmount()
    {
        return channelsAmount;
    }

    public void setChannelsAmount(int channelsAmount)
    {
        this.channelsAmount = channelsAmount;
    }
}
