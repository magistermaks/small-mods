package net.darktree.tbplugin;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.function.Supplier;
import net.minecraft.ChatFormatting;
import net.minecraft.DetectedVersion;
import net.minecraft.network.chat.Component;
import org.jspecify.annotations.NullMarked;

@NullMarked
public class MotdProvider extends TextProvider {

	public static final Component NAME = Component.literal("Slaves of Yggdrasil").withStyle(ChatFormatting.GOLD).withStyle(ChatFormatting.BOLD);

	private static Component runCommand(String cmd) {
		try {
			Process process = Runtime.getRuntime().exec(cmd);
			BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
			StringBuilder output = new StringBuilder();
			String line;

			while ((line = reader.readLine()) != null) {
				output.append(line).append(" ");
			}

			return Component.literal(output.toString().trim());
		} catch (Exception e) {
			return Component.literal("Oops!").withStyle(ChatFormatting.RED);
		}
	}

	public MotdProvider() {
		registerGenerated(() -> Component.literal("Over ").append(String.valueOf(random.nextInt(1000))).append(" gay furries online!"));
		registerSimple(Component.literal("Darkness shall come forth and consume all").withStyle(ChatFormatting.OBFUSCATED));
		registerSimple(Component.literal("Point of ").append(Component.literal("[[noreturn]]").withStyle(ChatFormatting.DARK_GRAY)).append("!"));
		registerSimple(Component.literal("The only winning move is ").append(Component.literal("not").withStyle(ChatFormatting.STRIKETHROUGH)).append(" to play!"));
		registerSimple(Component.literal("[Hyperlink Blocked]").withStyle(ChatFormatting.RED));

		// loadings
		registerLiteral("Reticulating the splines...");
		registerLiteral("Reticulating the memory conflux...");
		registerLiteral("Iterating recursive transforms...");
		registerLiteral("Calculating most probable deity to pray to...");
		registerLiteral("Updating autopsy report...");
		registerLiteral("HTTP 451: Unavailable For Legal Reasons!");
		registerLiteral("HTTP 418: I'm a Teapot!");
		registerLiteral("Assembling Java Bytecode...");
		registerLiteral("Runs on the Linux Kernel!");

		// personal
		registerLiteral("Jwisia has a jar of dirt!");
		registerLiteral("Skay sometimes visits us!");
		registerLiteral("A Music Room of our own!");

		// simples
		registerLiteral("The power of Java compels you!");
		registerLiteral("Runs on Ubuntu btw.");
		registerLiteral("Get in here or I'll get some TNT!");
		registerLiteral("Functionally deficient!");
		registerLiteral("Waxed Lightly Weathered Cut Copper Stairs!");
		registerLiteral("The answer is 42!");
		registerLiteral("Replay after 108 minutes!");
		registerLiteral("An offer you can't refuse!");
		registerLiteral("Did you try to log out and in again?");
		registerLiteral("So say we all!");
		registerLiteral("Show must go on!");
		registerLiteral("Party like it's 0x780 again!");
		registerLiteral("The cake is a pumpkin pie!");
		registerLiteral("Mirror, Mirror on the wall!");
		registerLiteral("The design is very human!");
		registerLiteral("Next best thing after the Torment Nexus!");
		registerLiteral("Clods! Clods! Clods!");
		registerLiteral("The server is mysterious and important!");
		registerLiteral("Spoken Unbroken!");
		registerLiteral("Triple Fault!");
		registerLiteral("Pesky Bee!");
		registerLiteral("Green is not a creative color!");
		registerLiteral("Won't be big and professional!");
		registerLiteral("Nothing ever stays dead!");
		registerLiteral("Oll Korrect!");
		registerLiteral("Bailing out, you are on your own now.");
		registerLiteral("Most Vexing Parse!");
		registerLiteral("Verilated down to logic itself!");
		registerLiteral("Die Fäden in der Hand!");
		registerLiteral("Two thousand one hundred thirty-seven states!");
		registerLiteral("Praise the Allied Mastercomputer!");
		registerLiteral("Everything will be Gloinks!");
		registerLiteral("End of line.");
		registerLiteral("Counting down. All functions nominal.");
		registerLiteral("The truth of the Opera House!");
		registerLiteral("I struggle to accept being a bug!");
		registerLiteral("...is this reaching you?");
		registerLiteral("Keepsake from times long past!");
		registerLiteral("Erratic Pulse!");
		registerLiteral("Stop having it be closed!");
		registerLiteral("Several people are typing...");
		registerLiteral("The end is never the end is never the...");
		registerLiteral("4022 saved, No survivors.");
		registerLiteral("In matters vegetable, animal, and mineral!");
		registerLiteral("Yes, do as I say!");
		registerLiteral("Immensely complex and high risk!");
		registerLiteral("Ten billion percent!");
		registerLiteral("Appreciate that it happened!");
		registerLiteral("So it has come to this!");
		registerLiteral("Protect by securely containing!");
		registerLiteral("Remember the Cant!");
		registerLiteral("A glimmer of potential!");
		registerLiteral("What an unfortunate development!");
		registerLiteral("Snuff out the light!");
		registerLiteral("Furthering the question asked!");
		registerLiteral("Dear delicious friends!");
		registerLiteral("Pointy end up!");
		registerLiteral("Grow factory must!");
		registerLiteral("Human beings are a disease!");
		registerLiteral("Endless forms most beautiful!");
		registerLiteral("Mote of dust in a sunbeam!");
		registerLiteral("Nothing but the rain, sir.");
		registerLiteral("It sparkles and shimmers!");
		registerLiteral("It shines and delights!");
		registerLiteral("Here fantasy and fun come to life!");
		registerLiteral("Restate my assumptions...");
		registerLiteral("Welcome to the grid!");
		registerLiteral("java.lang.NullPointerException");
		registerLiteral("The pines were roaring on the height!");
		registerLiteral("Now covered in diiiiiiiirt!");
		registerLiteral("One game to rule them all!");
		registerLiteral("Cucumber under the sea!");
		registerLiteral("A penny for a needle!");
		registerLiteral("Free Cthulhu inside!");
		registerLiteral("Deus ex machina!");
		registerLiteral("Tempus fugit, minecraft manet!");
		registerLiteral("The prophecy is true!");
		registerLiteral("It hurt itself in its confusion!");
		registerLiteral("Just a happy little accident!");
		registerLiteral("It Just Works!");
		registerLiteral("The consequences of computerization...");
		registerLiteral("Not all those who wander are lost!");
		registerLiteral("Cogito, ergo sum!");
		registerLiteral("The truth is out there!");
		registerLiteral("Hit by lightning and bitten by a cobra!");
		registerLiteral("Now with snowier snow!");
		registerLiteral("Brothers of the mine rejoice!");
		registerLiteral("Everything goes dark, and you die.");
		registerLiteral("Ehtohleh! Pukolatte!");
		registerLiteral("Artificer feels nice to look at!");
		registerLiteral("Controversial, yet so brave!");
		registerLiteral("Tired of winning?");
		registerLiteral("Awwww man!");
		registerLiteral("Nanomachines, son!");
		registerLiteral("Hello World!");
		registerLiteral("Any% Glichless!");
		registerLiteral("Sudo give @s coffee!");
		registerLiteral("So unbecoming of a Goetia!");
		registerLiteral("Execute order 67!");
		registerLiteral("Viridescent!");
		registerLiteral("A feast for Pazuzu!");
		registerLiteral("Space king, king of space!");
		registerLiteral("Must have been the wind...");
		registerLiteral("Localized entirely within your kitchen!");
		registerLiteral("Segalanya hanya ada di Jaya Abadi!");
		registerLiteral("Every copy is personalized!");
		registerLiteral("I will become back my money!");
		registerLiteral("To shreds you say?!");
		registerLiteral("Nicest gate I've met!");
		registerLiteral("It insists upon itself!");
		registerLiteral("Alone for 2,920 days!");
		registerLiteral("This vexes me...");
		registerLiteral("Flash of unstyled content!");
		registerLiteral("Folray with a hint of Strantan!");
		registerLiteral("Rubinare with a hint of Uvid!");
		registerLiteral("Casualties: Unknown");
		registerLiteral("Now avaible in Zima Blue!");
		registerLiteral("Now and forever!");
		registerLiteral("Genuine stupidity!");
		registerLiteral("Evviva L’arte!");
	}

	public Component getName() {
		Component version = Component.literal(DetectedVersion.tryDetectVersion().name()).withStyle(ChatFormatting.YELLOW);
		return Component.empty().append(NAME).append(" (").append(version).append(")\n");
	}

	public Component getMotd() {
		return get();
	}

}
