package com.nhlStenden.gamingPC;

import java.util.ArrayList;
import java.util.List;

public class Motherboard
{
    private int maxSlots;
    private List<SSD> ssds;
    private List<SoundCard> soundCards;
    private List<GraphicsCard> graphicsCards;

    public Motherboard(int maxSlots)
    {
        this.maxSlots = maxSlots;
        this.ssds = new ArrayList<>();
        this.soundCards = new ArrayList<>();
        this.graphicsCards = new ArrayList<>();
    }

    public int getMaxSlots() {
        return maxSlots;
    }

    public void setMaxSlots(int maxSlots) {
        this.maxSlots = maxSlots;
    }

    public List<SSD> getSsds() {
        return this.ssds;
    }

    public void setSsds(List<SSD> ssds) {
        this.ssds = ssds;
    }

    public void addSSD(SSD ssd)
    {
        this.ssds.add(ssd);
    }

    public void removeSSD(SSD ssd)
    {
        if (this.getSsds().contains(ssd))
        {
            this.ssds.remove(ssd);
        }
    }

    public List<SoundCard> getSoundCards() {
        return soundCards;
    }

    public void setSoundCards(List<SoundCard> SoundCards) {
        this.soundCards = SoundCards;
    }

    public void addSoundCard(SoundCard soundCard)
    {
        this.soundCards.add(soundCard);
    }

    public void removeSoundCard(SoundCard soundCard)
    {
        if (this.getSoundCards().contains(soundCard))
        {
            this.soundCards.remove(soundCard);
        }
    }

    public List<GraphicsCard> getGraphicsCards() {
        return graphicsCards;
    }

    public void setGraphicsCards(List<GraphicsCard> graphicsCards) {
        this.graphicsCards = graphicsCards;
    }

    public void addGraphicsCard(GraphicsCard graphicsCard)
    {
        this.graphicsCards.add(graphicsCard);
    }

    public void removeGraphicsCard(GraphicsCard graphicsCard)
    {
        if (this.getGraphicsCards().contains(graphicsCard))
        {
            this.graphicsCards.remove(graphicsCard);
        }

    }

    public float getVideoMemory()
    {
        float totalMemory = 0;
        for (GraphicsCard graphicsCard : this.getGraphicsCards())
        {
            totalMemory += graphicsCard.getMaxVideoMemory();
        }

        return totalMemory;
    }

    public SSD getDiskWithSpace(float requiredSpaceMB)
    {
        for (SSD ssd : this.getSsds())
        {
            if (ssd.getAvalibleMemory() >= requiredSpaceMB)
            {
                return ssd;
            }
        }

        return null;
    }

    public float getTotalMaxMemory()
    {
        float maxMemory = 0;
        for (SSD ssd : this.getSsds())
        {
            maxMemory += ssd.getMaxMemoryMB();
        }

        return maxMemory;
    }

    public float getTotalUsedMemory()
    {
        float usedMemory = 0;
        for (SSD ssd : this.getSsds())
        {
            usedMemory += ssd.getUsedMemoryMB();
        }

        return usedMemory;
    }
}
