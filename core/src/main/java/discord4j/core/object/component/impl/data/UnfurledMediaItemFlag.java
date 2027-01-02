package discord4j.core.object.component.impl.data;

import discord4j.core.object.component.impl.item.UnfurledMediaItem;

import java.util.EnumSet;
import java.util.Set;

/**
 * Represent the {@link UnfurledMediaItem} flags.
 *
 * @see
 * <a href="https://docs.discord.com/developers/components/reference#unfurled-media-item-unfurled-media-item-flags">https://docs.discord.com/developers/components/reference#unfurled-media-item-unfurled-media-item-flags</a>
 */
public enum UnfurledMediaItemFlag {
    /**
     * This image is animated.
     */
    IS_ANIMATED(0);

    /**
     * The underlying value as represented by Discord.
     */
    private final int value;

    /**
     * The flag value as represented by Discord.
     */
    private final int flag;

    /**
     * Constructs a {@code UnfurledMediaItem.Flag}.
     */
    UnfurledMediaItemFlag(final int value) {
        this.value = value;
        this.flag = 1 << value;
    }

    /**
     * Gets the underlying value as represented by Discord.
     *
     * @return The underlying value as represented by Discord
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Gets the flag value as represented by Discord.
     *
     * @return The flag value as represented by Discord
     */
    public int getFlag() {
        return this.flag;
    }

    /**
     * Gets the flags of {@link UnfurledMediaItem}. It is guaranteed that invoking {@link #getValue()} from the
     * returned enum will be
     * equal ({@code ==}) to the supplied {@code value}.
     *
     * @param value The flags value as represented by Discord
     * @return The {@link EnumSet} of flags
     */
    public static Set<UnfurledMediaItemFlag> of(final int value) {
        final EnumSet<UnfurledMediaItemFlag> flags = EnumSet.noneOf(UnfurledMediaItemFlag.class);
        for (final UnfurledMediaItemFlag flag : UnfurledMediaItemFlag.values()) {
            final long flagValue = flag.getFlag();
            if ((flagValue & value) == flagValue) {
                flags.add(flag);
            }
        }
        return flags;
    }

}
