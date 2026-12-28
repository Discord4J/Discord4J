package discord4j.core.object.component.impl.item.menu_action;

import discord4j.core.object.component.attribute.ICanHaveCustomId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.component.impl.item.MenuActionItem;
import discord4j.core.object.component.kind.ActionComponent;
import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class ActionMenuActionItem extends MenuActionItem
        implements IMutable<ActionMenuActionItem, MenuActionItemComponentData.Builder>, ActionComponent,
        ICanHaveCustomId {

    public static ActionMenuActionItem of(MenuActionItemComponentData data) {
        return new ActionMenuActionItem(data);
    }

    protected ActionMenuActionItem(MenuActionItemComponentData data) {
        super(data);
    }

    @Override
    public ActionMenuActionItem withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    @Override
    public ActionMenuActionItem withCustomId(String customId) {
        return this.create(builder -> builder.customId(Possible.ofNullable(customId)));
    }

    @Override
    public ActionMenuActionItem withStyle(MenuActionItemStyle style) {
        return this.create(builder -> builder.style(style.getValue()));
    }

    @Override
    public ActionMenuActionItem withUrl(@Nullable String url) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ActionMenuActionItem withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    @Override
    public ActionMenuActionItem withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.ofNullable(description)));
    }

    @Override
    public ActionMenuActionItem withEmoji(@Nullable Emoji emoji) {
        return this.create(builder -> builder.emoji(Possible.ofNullable(emoji).map(Emoji::asEmojiData)));
    }

    @Override
    public ActionMenuActionItem withDisabled() {
        return this.withDisabled(true);
    }

    @Override
    public ActionMenuActionItem withDisabled(boolean disabled) {
        return this.create(builder -> builder.disabled(disabled));
    }

    @Override
    public ActionMenuActionItem mutate(Consumer<MenuActionItemComponentData.Builder> builderMutator) {
        MenuActionItemComponentData.Builder dataBuilder = MenuActionItemComponentData.builder().from(this.getData());
        builderMutator.accept(dataBuilder);
        return new ActionMenuActionItem(dataBuilder.build());
    }
}
