package discord4j.core.object.component.impl.data;

import discord4j.core.object.component.impl.item.UnfurledMediaItem;

import java.util.EnumSet;
import java.util.Set;

/**
 * Represent the content scan metadata flags of {@link UnfurledMediaItem}.
 *
 * @see
 * <a href="https://docs.discord.com/developers/components/reference#unfurled-media-item-content-scan-metadata-structure">https://docs.discord.com/developers/components/reference#unfurled-media-item-content-scan-metadata-structure</a>
 */
public enum ContentScanMetadataFlag {
    /**
     * This media was flagged as explicit by Discord’s content scanning.
     */
    IS_EXPLICIT_CONTENT(0),
    /**
     * This media was flagged as gore by Discord’s content scanning.
     */
    IS_GORE_CONTENT(1),
    /**
     * This media was flagged as self-harm by Discord’s content scanning.
     */
    IS_SELF_HARM_CONTENT(2);

    /**
     * The underlying value as represented by Discord.
     */
    private final int value;

    /**
     * The flag value as represented by Discord.
     */
    private final int flag;

    /**
     * Constructs a {@code ContentScanMetadataFlag}.
     */
    ContentScanMetadataFlag(final int value) {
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
     * Gets the flags of {@link ContentScanMetadata}. It is guaranteed that invoking {@link #getValue()} from the
     * returned enum will be
     * equal ({@code ==}) to the supplied {@code value}.
     *
     * @param value The flags value as represented by Discord
     * @return The {@link EnumSet} of flags
     */
    public static Set<ContentScanMetadataFlag> of(final int value) {
        final EnumSet<ContentScanMetadataFlag> flags = EnumSet.noneOf(ContentScanMetadataFlag.class);
        for (final ContentScanMetadataFlag flag : ContentScanMetadataFlag.values()) {
            final long flagValue = flag.getFlag();
            if ((flagValue & value) == flagValue) {
                flags.add(flag);
            }
        }
        return flags;
    }
}
