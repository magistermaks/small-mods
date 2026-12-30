package net.darktree.tbplugin;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.RandomSource;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class TextProvider implements Supplier<Component> {

	private List<Supplier<Component>> texts = new ArrayList<>();
	public RandomSource random = RandomSource.createThreadSafe();

	public Style getDefaultStyle() {
		return Style.EMPTY;
	}

	public void registerGenerated(Supplier<Component> supplier) {
		texts.add(supplier);
	}

	public void registerSimple(Component text) {
		registerGenerated(() -> text);
	}

	public void registerLiteral(String literal) {
		registerSimple(Component.literal(literal).setStyle(getDefaultStyle()));
	}

	@Override
	public Component get() {
		return texts.get(random.nextInt(texts.size())).get();
	}

}
