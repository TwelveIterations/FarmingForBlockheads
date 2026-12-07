package net.blay09.mods.farmingforblockheads.menu;

import net.minecraft.world.Container;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class ShippingBinOutputSlot extends Slot {
    public ShippingBinOutputSlot(Container container, int slot, int x, int y) {
        super(container, slot, x, y, Section.RESULT);
    }

    @Override
    public boolean mayPlace(ItemStack itemStack) {
        return false;
    }
}
