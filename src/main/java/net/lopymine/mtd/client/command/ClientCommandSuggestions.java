package net.lopymine.mtd.client.command;

import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.function.Supplier;

//? if >=26.4 {
/*import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.suggestion.*;
import java.util.concurrent.CompletableFuture;
import net.minecraft.commands.suggestions.*;
*///?} else {
import net.minecraft.commands.SharedSuggestionProvider;
//?}

public class ClientCommandSuggestions {

	public static <S> SuggestionProvider<S> of(Supplier<? extends Iterable<String>> values) {
		//? if >=26.4 {
		/*return new ClientSuggestion(values).toBrigadier();
		*///?} else {
		return (context, builder) -> SharedSuggestionProvider.suggest(values.get(), builder);
		//?}
	}

	//? if >=26.4 {
	/*private record ClientSuggestion(Supplier<? extends Iterable<String>> values) implements SerializableCustomSuggestion {

		@Override
		public SerializableCustomSuggestion.Type<ClientSuggestion> type() {
			return SerializableCustomSuggestion.singletonType(this);
		}

		@Override
		public CompletableFuture<Suggestions> generate(CommandContext<? extends SuggestionContext> context, SuggestionsBuilder builder) {
			return SuggestionContext.suggest(this.values.get(), builder);
		}
	}
	*///?}
}
