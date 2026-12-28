package discord4j.core.object.component.impl.item.menu_action;

import discord4j.core.object.component.attribute.ICanHaveUrl;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.component.impl.item.MenuActionItem;
import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class LinkMenuActionItem extends MenuActionItem
        implements IMutable<LinkMenuActionItem, MenuActionItemComponentData.Builder>, ICanHaveUrl {

    public static LinkMenuActionItem of(MenuActionItemComponentData data) {
        return new LinkMenuActionItem(data);
    }

    protected LinkMenuActionItem(MenuActionItemComponentData data) {
        super(data);
    }

    @Override
    public LinkMenuActionItem withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    @Override
    public LinkMenuActionItem withStyle(MenuActionItemStyle style) {
        throw new UnsupportedOperationException();
    }

    @Override
    public LinkMenuActionItem withUrl(@Nullable String url) {
        return this.create(builder -> builder.url(Possible.ofNullable(url)));
    }

    @Override
    public LinkMenuActionItem withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    @Override
    public LinkMenuActionItem withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.ofNullable(description)));
    }

    @Override
    public LinkMenuActionItem withEmoji(@Nullable Emoji emoji) {
        return this.create(builder -> builder.emoji(Possible.ofNullable(emoji).map(Emoji::asEmojiData)));
    }

    @Override
    public LinkMenuActionItem withDisabled() {
        return this.withDisabled(true);
    }

    @Override
    public LinkMenuActionItem withDisabled(boolean disabled) {
        return this.create(builder -> builder.disabled(disabled));
    }

    @Override
    public LinkMenuActionItem mutate(Consumer<MenuActionItemComponentData.Builder> builderMutator) {
        MenuActionItemComponentData.Builder dataBuilder = MenuActionItemComponentData.builder().from(this.getData());
        builderMutator.accept(dataBuilder);
        return new LinkMenuActionItem(dataBuilder.build());
    }
}
