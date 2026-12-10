package discord4j.core.object.component.impl.data;

import discord4j.core.object.component.impl.layout.Separator;

public enum SpacingSize {
    SMALL(1),
    LARGE(2),
    ;

    private final int value;

    SpacingSize(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static SpacingSize of(int value) {
        switch (value) {
            case 1:
                return SMALL;
            case 2:
                return LARGE;
            default:
                throw new UnsupportedOperationException("Unknown SpacingSize: " + value);
        }
    }
}
