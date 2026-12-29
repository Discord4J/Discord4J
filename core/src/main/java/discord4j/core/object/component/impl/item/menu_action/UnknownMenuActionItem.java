package discord4j.core.object.component.impl.item.menu_action;

import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.component.impl.item.MenuActionItem;
import discord4j.discordjson.json.component.MenuActionItemComponentData;

import java.util.function.Consumer;

/**
 * Represent a MenuActionItem with an unknown style
 */
public class UnknownMenuActionItem extends MenuActionItem<UnknownMenuActionItem> {

    public static UnknownMenuActionItem of(MenuActionItemComponentData data) {
        return new UnknownMenuActionItem(data);
    }

    protected UnknownMenuActionItem(MenuActionItemComponentData data) {
        super(data);
    }

    @Override
    public UnknownMenuActionItem withStyle(MenuActionItemStyle style) {
        throw new UnsupportedOperationException();
    }

    @Override
    public UnknownMenuActionItem mutate(Consumer<MenuActionItemComponentData.Builder> builderMutator) {
        throw new UnsupportedOperationException();
    }
}
