package discord4j.core.object.component.impl.data;

/**
 * A button's style is what determines its color and whether it has a custom id or a url.
 *
 * @see
 * <a href="https://discord.com/developers/docs/interactions/message-components#buttons-button-styles">Button Styles</a>
 */
public enum ButtonStyle {

    UNKNOWN(-1),
    PRIMARY(1),
    SECONDARY(2),
    SUCCESS(3),
    DANGER(4),
    LINK(5),
    PREMIUM(6);

    private final int value;

    ButtonStyle(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static ButtonStyle of(int value) {
        switch (value) {
            case 1:
                return ButtonStyle.PRIMARY;
            case 2:
                return ButtonStyle.SECONDARY;
            case 3:
                return ButtonStyle.SUCCESS;
            case 4:
                return ButtonStyle.DANGER;
            case 5:
                return ButtonStyle.LINK;
            case 6:
                return ButtonStyle.PREMIUM;
            default:
                return ButtonStyle.UNKNOWN;
        }
    }
}
