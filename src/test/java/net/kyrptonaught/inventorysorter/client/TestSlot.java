package net.kyrptonaught.inventorysorter.client;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;

public class TestSlot extends Slot {
    public TestSlot(Container container, int index, int x, int y) {
        super(container, index, x, y/*? if >= 26.4 {*/, Slot.Section.CONTAINER/*?}*/);
    }
}
