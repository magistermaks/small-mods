package net.darktree.tbplugin;

import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;
import net.minecraft.util.math.random.Random;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class TextProvider implements Supplier<Text> {

	private List<Supplier<Text>> texts = new ArrayList<>();
	public Random random = Random.createThreadSafe();

	public Style getDefaultStyle() {
		return Style.EMPTY;
	}

	public void registerGenerated(Supplier<Text> supplier) {
		texts.add(supplier);
	}

	public void registerSimple(Text text) {
		registerGenerated(() -> text);
	}

	public void registerLiteral(String literal) {
		registerSimple(Text.literal(literal).setStyle(getDefaultStyle()));
	}

	@Override
	public Text get() {
		return texts.get(random.nextInt(texts.size())).get();
	}

}
