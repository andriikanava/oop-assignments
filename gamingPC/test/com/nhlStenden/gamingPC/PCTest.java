package com.nhlStenden.gamingPC;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PCTest {

    @Test
    void installGame_success() {
        Motherboard motherboard = new Motherboard(5);
        PC pc = new PC(motherboard);
        SSD ssd = new SSD(5000, 0);
        GraphicsCard graphicsCard = new GraphicsCard(12347, 5000);
        pc.getMotherboard().addSSD(ssd);
        pc.getMotherboard().addGraphicsCard(graphicsCard);

        Game game = new Game(4500, 3000, "HUi");

        pc.installGame(game);

        assertEquals(game, pc.getMotherboard().getSsds().get(0).getGames().get(0));
        assertEquals(4500, pc.getMotherboard().getSsds().get(0).getUsedMemoryMB());
    }

    @Test
    void isEnoughSpaceLeft_excpectedTrue() {
        Motherboard motherboard = new Motherboard(5);
        PC pc = new PC(motherboard);
        SSD ssd = new SSD(5000, 0);
        GraphicsCard graphicsCard = new GraphicsCard(12347, 5000);
        pc.getMotherboard().addSSD(ssd);
        pc.getMotherboard().addGraphicsCard(graphicsCard);

        Boolean isEnoughSpaceLeft = pc.isEnoughSpaceLeft();

        assertEquals(true, isEnoughSpaceLeft);
    }

    @Test
    void isEnoughSpaceLeft_excpectedFalse() {
        Motherboard motherboard = new Motherboard(5);
        PC pc = new PC(motherboard);
        SSD ssd = new SSD(100, 99);
        GraphicsCard graphicsCard = new GraphicsCard(12347, 5000);
        pc.getMotherboard().addSSD(ssd);
        pc.getMotherboard().addGraphicsCard(graphicsCard);

        Boolean isEnoughSpaceLeft = pc.isEnoughSpaceLeft();

        assertEquals(false, isEnoughSpaceLeft);
    }
}