package discord4j.core.object.component.impl.data;

/**
 * Represent a {@link discord4j.core.object.component.impl.Thumbnail} size
 * @apiNote Thumbnails are square. Responsive sizes switch to a smaller size when the message has less room to display.
 * @see <a href="https://docs.discord.com/developers/components/reference#thumbnail-thumbnail-sizes">Thumbnail size</a>
 */
public enum ThumbnailSize {

    LARGE_RESPONSIVE(0),
    LARGE(1),
    MEDIUM_RESPONSIVE(2),
    MEDIUM(3),
    SMALL(4);

    private final int value;

    ThumbnailSize(int value) {
        this.value = value;
    }

    /**
     * Get the discord api value for this size
     *
     * @return The discord api value
     */
    public int getValue() {
        return this.value;
    }

    /**
     * Get the size corresponding to the discord api value
     *
     * @param value A discord api value
     * @return The corresponding size, or {@code LARGE_RESPONSIVE} as fallback
     */
    public static ThumbnailSize of(int value) {
        switch (value) {
            case 0:
                return ThumbnailSize.LARGE_RESPONSIVE;
            case 1:
                return ThumbnailSize.LARGE;
            case 2:
                return ThumbnailSize.MEDIUM_RESPONSIVE;
            case 3:
                return ThumbnailSize.MEDIUM;
            case 4:
                return ThumbnailSize.SMALL;
            default:
                break;
        }

        return ThumbnailSize.LARGE_RESPONSIVE;
    }
}
