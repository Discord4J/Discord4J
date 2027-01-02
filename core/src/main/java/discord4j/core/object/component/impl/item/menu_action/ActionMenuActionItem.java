package discord4j.core.object.component.impl.item.menu_action;

import discord4j.core.object.component.attribute.ICanHaveCustomId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.component.impl.item.MenuActionItem;
import discord4j.core.object.component.kind.ActionComponent;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

/**
 * Represent a MenuActionItem with a style of DEFAULT or DANGER
 */
public class ActionMenuActionItem
        extends MenuActionItem<ActionMenuActionItem>
        implements ActionComponent,
        IMutable<ActionMenuActionItem, MenuActionItemComponentData.Builder>,
        ICanHaveCustomId<ActionMenuActionItem, MenuActionItemComponentData.Builder> {

    public static ActionMenuActionItem of(MenuActionItemComponentData data) {
        return new ActionMenuActionItem(data);
    }

    protected ActionMenuActionItem(MenuActionItemComponentData data) {
        super(data);
    }

    @Override
    public ActionMenuActionItem withStyle(MenuActionItemStyle style) {
        return this.mutate(builder -> builder.style(style.getValue()));
    }

    @Override
    public ActionMenuActionItem withUrl(@Nullable String url) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ActionMenuActionItem mutate(Consumer<MenuActionItemComponentData.Builder> builderMutator) {
        MenuActionItemComponentData.Builder dataBuilder = MenuActionItemComponentData.builder().from(this.getData());
        builderMutator.accept(dataBuilder);
        return new ActionMenuActionItem(dataBuilder.build());
    }
}
