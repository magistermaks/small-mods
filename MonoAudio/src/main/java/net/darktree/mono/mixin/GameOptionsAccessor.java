package net.darktree.mono.mixin;

import net.darktree.mono.client.SoundMode;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Options.class)
public interface GameOptionsAccessor {

	@Accessor("directionalAudio")
	OptionInstance<SoundMode> getRealDirectionalAudio();

}
