package discord4j.core.object.component.impl.item.menu_action;

import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.component.impl.item.MenuActionItem;
import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import org.jspecify.annotations.Nullable;

public class UnknownMenuActionItem extends MenuActionItem {

    public static UnknownMenuActionItem of(MenuActionItemComponentData data) {
        return new UnknownMenuActionItem(data);
    }

    protected UnknownMenuActionItem(MenuActionItemComponentData data) {
        super(data);
    }

    @Override
    public MenuActionItem withComponentId(@Nullable Integer componentId) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuActionItem withDisabled() {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuActionItem withDisabled(boolean disabled) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuActionItem withDescription(@Nullable String description) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuActionItem withEmoji(@Nullable Emoji emoji) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuActionItem withUrl(@Nullable String url) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuActionItem withLabel(String label) {
        throw new UnsupportedOperationException();
    }

    @Override
    public MenuActionItem withStyle(MenuActionItemStyle style) {
        throw new UnsupportedOperationException();
    }
}
