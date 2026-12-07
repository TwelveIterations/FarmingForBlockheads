package net.blay09.mods.farmingforblockheads.loot;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.advancements.predicates.ItemPredicate;
import net.minecraft.util.context.ContextKey;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.ValidationContext;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;

import java.util.Set;

public record ShipmentContainsCondition(ItemPredicate item) implements LootItemCondition.ContextUser {

    public static final MapCodec<ShipmentContainsCondition> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ItemPredicate.CODEC.fieldOf("item").forGetter(ShipmentContainsCondition::item)
    ).apply(instance, ShipmentContainsCondition::new));

    @Override
    public MapCodec<ShipmentContainsCondition> codec() {
        return MAP_CODEC;
    }

    @Override
    public Set<ContextKey<?>> requiredContextParams() {
        return Set.of(ModLootContextParams.SHIPMENT_ITEMS);
    }

    @Override
    public void validate(ValidationContext context) {
    }

    @Override
    public boolean test(LootContext context) {
        final var soldItems = context.getOptional(ModLootContextParams.SHIPMENT_ITEMS);
        return soldItems != null && soldItems.stream().anyMatch(item);
    }
}
