package com.nhlStenden.gamingPC;

import java.util.ArrayList;
import java.util.List;

public class SSD
{
    private int usedSlots;
    private float maxMemoryMB;
    private float usedMemoryMB;
    private List<Game> games;

    public SSD(float maxMemoryMB, float usedMemoryMB) {
        this.maxMemoryMB = maxMemoryMB;
        this.usedMemoryMB = usedMemoryMB;
        this.games = new ArrayList<>();
        if (maxMemoryMB < 2048)
        {
            this.usedSlots = 1;
        }
        else
        {
            this.usedSlots = 2;
        }
    }

    public int getUsedSlots()
    {
        return usedSlots;
    }

    public void setUsedSlots(int usedSlots)
    {
        this.usedSlots = usedSlots;
    }

    public float getMaxMemoryMB()
    {
        return maxMemoryMB;
    }

    public void setMaxMemoryMB(float maxMemoryMB)
    {
        this.maxMemoryMB = maxMemoryMB;
    }

    public float getUsedMemoryMB()
    {
        return usedMemoryMB;
    }

    public void setUsedMemoryMB(float usedMemoryMB)
    {
        this.usedMemoryMB = usedMemoryMB;
    }

    public List<Game> getGames() {
        return games;
    }

    public void setGames(List<Game> games) {
        this.games = games;
    }

    public void addGame(Game game)
    {
        this.games.add(game);
        this.usedMemoryMB += game.getRequiredSpace();
    }

    public void removeGame(Game game)
    {
        if (this.getGames().contains(game))
        {
            this.games.remove(game);
            this.usedMemoryMB += -game.getRequiredSpace();
        }
    }

    public float getAvalibleMemory()
    {
        return this.getMaxMemoryMB() - this.getUsedMemoryMB();
    }
}
