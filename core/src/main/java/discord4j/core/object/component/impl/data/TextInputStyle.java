package discord4j.core.object.component.impl.data;

/**
 * A text input's style is what determines its size and behavior
 *
 * @see
 * <a href="https://discord.com/developers/docs/interactions/message-components#text-inputs-text-input-styles">Text Input Styles</a>
 */
public enum TextInputStyle {

    UNKNOWN(-1),
    SHORT(1),
    PARAGRAPH(2);

    private final int value;

    TextInputStyle(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static TextInputStyle of(int value) {
        switch (value) {
            case 1:
                return TextInputStyle.SHORT;
            case 2:
                return TextInputStyle.PARAGRAPH;
            default:
                return TextInputStyle.UNKNOWN;
        }
    }
}
