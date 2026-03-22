package com.nhlStenden.gamingPC;

public class Game
{
    private float requiredSpace;
    private float requiredVideoMemory;
    private String title;

    public Game(float requiredSpace, float requiredVideoMemory, String title)
    {
        this.requiredSpace = requiredSpace;
        this.requiredVideoMemory = requiredVideoMemory;
        this.title = title;
    }

    public float getRequiredSpace()
    {
        return requiredSpace;
    }

    public void setRequiredSpace(float requiredSpace)
    {
        this.requiredSpace = requiredSpace;
    }

    public float getRequiredVideoMemory() {
        return requiredVideoMemory;
    }

    public void setRequiredVideoMemory(float requiredVideoMemory)
    {
        this.requiredVideoMemory = requiredVideoMemory;
    }

    public String getTitle()
    {
        return title;
    }

    public void setTitle(String title)
    {
        this.title = title;
    }
}
