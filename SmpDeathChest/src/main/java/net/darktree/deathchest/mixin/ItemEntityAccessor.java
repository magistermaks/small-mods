package net.darktree.deathchest.mixin;

import net.minecraft.world.entity.item.ItemEntity;
import org.jspecify.annotations.NullMarked;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@NullMarked
@Mixin(ItemEntity.class)
public interface ItemEntityAccessor {

	@Accessor("health")
	void setHealth(int health);

	@Accessor("health")
	int getHealth();

}
