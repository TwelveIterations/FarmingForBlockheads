package net.blay09.mods.farmingforblockheads.menu;

import net.blay09.mods.farmingforblockheads.recipe.MarketRecipeDisplay;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.RecipeDisplayEntry;
import net.minecraft.world.item.crafting.display.SlotDisplayContext;
import net.minecraft.world.level.Level;
import org.jspecify.annotations.Nullable;

public class MarketListingSlot extends FakeSlot {

    private final Level level;
    private @Nullable RecipeDisplayEntry recipeDisplayEntry;

    public MarketListingSlot(Container container, int slotId, int x, int y, Level level) {
        super(container, slotId, x, y, Section.CONTAINER);
        this.level = level;
    }

    @Override
    public ItemStack getItem() {
        if (recipeDisplayEntry != null) {
            final var display = recipeDisplayEntry.display();
            if (display instanceof MarketRecipeDisplay marketRecipeDisplay) {
                return marketRecipeDisplay.icon().resolveForFirstStack(SlotDisplayContext.fromLevel(level));
            } else {
                return display.result().resolveForFirstStack(SlotDisplayContext.fromLevel(level));
            }
        }
        return ItemStack.EMPTY;
    }

    @Override
    public boolean hasItem() {
        return recipeDisplayEntry != null;
    }

    @Override
    public boolean isActive() {
        return recipeDisplayEntry != null;
    }

    public void setRecipeDisplayEntry(@Nullable RecipeDisplayEntry recipeDisplayEntry) {
        this.recipeDisplayEntry = recipeDisplayEntry;
    }

    public @Nullable RecipeDisplayEntry getRecipeDisplayEntry() {
        return recipeDisplayEntry;
    }

}
