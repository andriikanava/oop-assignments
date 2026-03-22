package com.nhlStenden.gamingPC;

public class PC
{
    private Motherboard motherboard;

    public PC(Motherboard motherboard)
    {
        this.motherboard = motherboard;
    }

    public Motherboard getMotherboard()
    {
        return motherboard;
    }

    public void setMotherboard(Motherboard motherboard)
    {
        this.motherboard = motherboard;
    }

    public void installGame(Game game)
    {
        if (motherboard.getVideoMemory() <= game.getRequiredVideoMemory())
        {
            throw new RuntimeException("Not enough video memory");
        }
        SSD ssd = motherboard.getDiskWithSpace(game.getRequiredSpace());
        if (ssd != null)
        {
            ssd.addGame(game);
        }
        else
        {
            throw new RuntimeException("Not enough space on ssds");
        }
    }

    public boolean isEnoughSpaceLeft()
    {
        if (100 - motherboard.getTotalUsedMemory() / motherboard.getTotalMaxMemory() * 100 <= 1)
        {
            return false;
        }

        return true;
    }
}
