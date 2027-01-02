package discord4j.core.object.component.impl.item.menu_action;

import discord4j.core.object.component.attribute.ICanHaveUrl;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.component.impl.item.MenuActionItem;
import discord4j.discordjson.json.component.MenuActionItemComponentData;

import java.util.function.Consumer;

/**
 * Represent a MenuActionItem with a style of DEFAULT or LINK
 */
public class LinkMenuActionItem
        extends MenuActionItem<LinkMenuActionItem>
        implements IMutable<LinkMenuActionItem, MenuActionItemComponentData.Builder>,
        ICanHaveUrl<LinkMenuActionItem, MenuActionItemComponentData.Builder> {

    public static LinkMenuActionItem of(MenuActionItemComponentData data) {
        return new LinkMenuActionItem(data);
    }

    protected LinkMenuActionItem(MenuActionItemComponentData data) {
        super(data);
    }

    @Override
    public LinkMenuActionItem withStyle(MenuActionItemStyle style) {
        throw new UnsupportedOperationException();
    }

    @Override
    public LinkMenuActionItem mutate(Consumer<MenuActionItemComponentData.Builder> builderMutator) {
        MenuActionItemComponentData.Builder dataBuilder = MenuActionItemComponentData.builder().from(this.getData());
        builderMutator.accept(dataBuilder);
        return new LinkMenuActionItem(dataBuilder.build());
    }
}
