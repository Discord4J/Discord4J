package discord4j.core.object.component.impl.data;

import discord4j.core.object.component.impl.item.UnfurledMediaItem;

public enum UnfurledMediaItemLoadingState {
    UNKNOWN(0),
    LOADING(1),
    LOADED_SUCCESS(2),
    LOADED_NOT_FOUND(3);

    private final int value;

    UnfurledMediaItemLoadingState(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static UnfurledMediaItemLoadingState of(int value) {
        switch (value) {
            case 1:
                return LOADING;
            case 2:
                return LOADED_SUCCESS;
            case 3:
                return LOADED_NOT_FOUND;

            case 0:
            default:
                return UNKNOWN;
        }
    }
}
