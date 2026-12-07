package net.blay09.mods.farmingforblockheads.menu;

import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

public class FakeSlot extends Slot {

    private ItemStack displayStack = ItemStack.EMPTY;

    public FakeSlot(Container container, int slotId, int x, int y, Section section) {
        super(container, slotId, x, y, section);
    }

    public void setDisplayStack(ItemStack itemStack) {
        this.displayStack = itemStack;
    }

    @Override
    public ItemStack getItem() {
        return displayStack;
    }

    @Override
    public boolean hasItem() {
        return !displayStack.isEmpty();
    }

    @Override
    public void set(ItemStack stack) {
        // NOP
    }

    @Override
    public ItemStack remove(int i) {
        return ItemStack.EMPTY;
    }

    @Override
    public void setChanged() {
        // NOP
    }

    @Override
    public int getMaxStackSize() {
        return 64;
    }

    @Override
    public boolean mayPlace(ItemStack itemStack) {
        return false;
    }

    @Override
    public boolean mayPickup(Player player) {
        return false;
    }

    @Override
    public boolean isFake() {
        return true;
    }
}
