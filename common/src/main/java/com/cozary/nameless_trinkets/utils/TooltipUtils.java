package com.cozary.nameless_trinkets.utils;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Consumer;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class TooltipUtils {

    private TooltipUtils() {}

    public static final Style LORE = Style.EMPTY.withColor(ChatFormatting.DARK_AQUA).withItalic(true);
    public static final Style BODY = Style.EMPTY.withColor(TextColor.fromRgb(0xE1E4E8));
    public static final Style BULLET = Style.EMPTY.withColor(TextColor.fromRgb(0x6C757D));
    public static final Style HINT = Style.EMPTY.withColor(TextColor.fromRgb(0x7E8790));
    private static final Map<String, Style> TAG_STYLES = new HashMap<>();

    static {
        // <val> numbers and numbers
        TAG_STYLES.put("val", Style.EMPTY.withColor(TextColor.fromRgb(0xFFD166)));

        // <dmg> damage
        TAG_STYLES.put("dmg", Style.EMPTY.withColor(TextColor.fromRgb(0xFF6B6B)));

        // <health> health
        TAG_STYLES.put("health", Style.EMPTY.withColor(TextColor.fromRgb(0x06D6A0)));

        // <shield> defense, mitigation, immunities
        TAG_STYLES.put("shield", Style.EMPTY.withColor(TextColor.fromRgb(0x3A86FF)));

        // <mobility> <-
        TAG_STYLES.put("mobility", Style.EMPTY.withColor(TextColor.fromRgb(0x00E5FF)));

        // <magic> "potion effects" and wathever you feel
        TAG_STYLES.put("magic", Style.EMPTY.withColor(TextColor.fromRgb(0xC77DFF)));

        // <fire> and related
        TAG_STYLES.put("fire", Style.EMPTY.withColor(TextColor.fromRgb(0xFF5400)));

        // <time> well
        TAG_STYLES.put("time", Style.EMPTY.withColor(TextColor.fromRgb(0xA5B4FC)));

        // <warn> bad things for the player
        TAG_STYLES.put("warn", Style.EMPTY.withColor(TextColor.fromRgb(0xEF476F)));

        // <xp> experience
        TAG_STYLES.put("xp", Style.EMPTY.withColor(TextColor.fromRgb(0x7FFF00)));

        // <utility>
        TAG_STYLES.put("utility", Style.EMPTY.withColor(TextColor.fromRgb(0xD4A373)));
    }

    private static final Pattern TAG_PATTERN = Pattern.compile("<([a-zA-Z]+)>(.*?)</\\1>");

    public static boolean isShiftDown() {
        return Minecraft.getInstance().hasShiftDown();
    }

    public static boolean isCtrlDown() {
        return InputConstants.isKeyDown(Minecraft.getInstance().getWindow(), InputConstants.KEY_LCONTROL);
    }

    public static void appendSpacer(Consumer<Component> tooltip) {
        tooltip.accept(Component.empty());
    }

    public static void appendDisabled(Consumer<Component> tooltip) {
        tooltip.accept(Component.translatable("tooltip.nameless_trinkets.isDisabled").withStyle(ChatFormatting.RED));
    }

    public static void appendLore(Consumer<Component> tooltip, String loreKey) {
        tooltip.accept(Component.translatable(loreKey).withStyle(LORE));
    }

    public static void appendShift(Consumer<Component> tooltip) {
        Component keyComponent = Component.translatable("key.keyboard.left.shift").withStyle(TAG_STYLES.get("val"));
        tooltip.accept(Component.translatable("tooltip.nameless_trinkets.hold_shift_keybind", keyComponent).withStyle(HINT));
    }

    public static void appendCtrl(Consumer<Component> tooltip) {
        Component keyComponent = Component.translatable("key.keyboard.left.control").withStyle(TAG_STYLES.get("val"));
        tooltip.accept(Component.translatable("tooltip.nameless_trinkets.hold_ctrl_keybind", keyComponent).withStyle(HINT));
    }

    public static void appendAttribute(Consumer<Component> tooltip, String name, String value) {
        MutableComponent bullet = Component.literal("◆ ").withStyle(BULLET);
        MutableComponent label = Component.literal(name + ": ").withStyle(BODY);
        MutableComponent valueComponent = Component.literal(value).withStyle(TAG_STYLES.get("val"));
        tooltip.accept(bullet.append(label).append(valueComponent));
    }

    public static MutableComponent parseStyled(String rawText) {
        MutableComponent root = Component.empty();
        Matcher matcher = TAG_PATTERN.matcher(rawText);
        int lastIndex = 0;

        while (matcher.find()) {
            if (matcher.start() > lastIndex) {
                root.append(Component.literal(rawText.substring(lastIndex, matcher.start())).withStyle(BODY));
            }

            String tagName = matcher.group(1).toLowerCase(Locale.ROOT);
            String content = matcher.group(2);
            Style style = TAG_STYLES.getOrDefault(tagName, BODY);

            root.append(Component.literal(content).withStyle(style));
            lastIndex = matcher.end();
        }

        if (lastIndex < rawText.length()) {
            root.append(Component.literal(rawText.substring(lastIndex)).withStyle(BODY));
        }

        return root;
    }

    public static void appendEffect(Consumer<Component> tooltip, String key, Object... args) {
        String translated = Component.translatable(key, args).getString();
        MutableComponent bullet = Component.literal("◆ ").withStyle(BULLET);
        tooltip.accept(bullet.append(parseStyled(translated)));
    }

    public static void appendFlickeringEffect(Consumer<Component> tooltip, String key, Object... args) {
        String translated = Component.translatable(key, args).getString();
        MutableComponent bullet = Component.literal("◆ ").withStyle(BULLET);
        Minecraft minecraft = Minecraft.getInstance();
        boolean isReadable = minecraft.player != null && minecraft.player.tickCount % 5 == 0;
        MutableComponent content = parseStyled(translated).withStyle(isReadable ? ChatFormatting.ITALIC : ChatFormatting.OBFUSCATED);
        tooltip.accept(bullet.append(content));
    }

    public static void appendDrawback(Consumer<Component> tooltip, String key, Object... args) {
        String translated = Component.translatable(key, args).getString();
        MutableComponent bullet = Component.literal("◇ ").withStyle(TAG_STYLES.get("warn"));
        tooltip.accept(bullet.append(parseStyled(translated)));
    }
}

