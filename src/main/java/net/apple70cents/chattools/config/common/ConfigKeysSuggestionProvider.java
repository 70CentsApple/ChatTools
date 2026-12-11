package net.apple70cents.chattools.config.common;

import com.mojang.brigadier.suggestion.SuggestionProvider;

//? if NEOFORGE && >=26.4 {
import net.minecraft.commands.suggestions.SuggestLiteralString;

import java.util.stream.Collectors;
//?}

import java.util.Map;
import java.util.stream.Stream;

public final class ConfigKeysSuggestionProvider {
    private ConfigKeysSuggestionProvider() {
    }

    public static <S> SuggestionProvider<S> forLevel(int level) {
    //? if NEOFORGE && >=26.4 {
        return new SuggestLiteralString(keysForLevel(level).collect(Collectors.toList())).toBrigadier();
    //?} else {
        /*return (context, builder) -> {
            keysForLevel(level).forEach(builder::suggest);
            return builder.buildFuture();
        };
    *///?}
    }

    private static Stream<String> keysForLevel(int level) {
        return ConfigGuiLoader.getKey2TypeMappings().entrySet().stream()
                .filter(entry -> includesType(level, entry.getValue()))
                .map(Map.Entry::getKey);
    }

    private static boolean includesType(int level, String type) {
        // level 1: only booleans
        // level 2: boolean, string, number, enums
        // level 3: anything except for FAQ and sub
        switch (String.valueOf(type)) {
            case "boolean":
                return true;
            case "FAQ":
            case "sub":
                return false;
            case "keycode":
            case "StringList":
            case "FormatterList":
            case "MacroList":
            case "BubbleList":
            case "ResponderList":
            case "CustomJoinMessageList":
                return level == 3;
            default:
                return level >= 2;
        }
    }
}
