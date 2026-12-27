/*
 * This file is part of Discord4J.
 *
 * Discord4J is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Discord4J is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Discord4J. If not, see <http://www.gnu.org/licenses/>.
 */
package discord4j.core.object.component.impl.item;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.ICanBeDisabledComponent;
import discord4j.core.object.component.attribute.ICanHaveCustomIdComponent;
import discord4j.core.object.component.attribute.ICanHaveDescriptionComponent;
import discord4j.core.object.component.attribute.ICanHaveEmojiComponent;
import discord4j.core.object.component.attribute.ICanHaveUrlComponent;
import discord4j.core.object.component.attribute.IHasLabelComponent;
import discord4j.core.object.component.attribute.IHasStyleComponent;
import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.ImmutableMenuActionItemComponentData;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class MenuActionItem extends Component<MenuActionItemComponentData>
        implements IHasStyleComponent<MenuActionItemStyle>, ICanHaveCustomIdComponent, IHasLabelComponent,
        ICanHaveDescriptionComponent, ICanHaveEmojiComponent, ICanHaveUrlComponent, ICanBeDisabledComponent {

    public static MenuActionItem of(MenuActionItemComponentData data) {
        return new MenuActionItem(data);
    }

    public static MenuActionItem ofDefault(String customId, String label) {
        return new MenuActionItem(MenuActionItemComponentData.builder()
                .style(MenuActionItemStyle.DEFAULT.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    public static MenuActionItem ofDanger(String customId, String label) {
        return new MenuActionItem(MenuActionItemComponentData.builder()
                .style(MenuActionItemStyle.DANGER.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    public static MenuActionItem ofLink(String label, String url) {
        return new MenuActionItem(MenuActionItemComponentData.builder()
                .style(MenuActionItemStyle.LINK.getValue())
                .label(label)
                .url(url)
                .build());
    }

    public static MenuActionItem ofDefault(int componentId, String customId, String label) {
        return new MenuActionItem(MenuActionItemComponentData.builder()
                .id(componentId)
                .style(MenuActionItemStyle.DEFAULT.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    public static MenuActionItem ofDanger(int componentId, String customId, String label) {
        return new MenuActionItem(MenuActionItemComponentData.builder()
                .id(componentId)
                .style(MenuActionItemStyle.DANGER.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    public static MenuActionItem ofLink(int componentId, String label, String url) {
        return new MenuActionItem(MenuActionItemComponentData.builder()
                .id(componentId)
                .style(MenuActionItemStyle.LINK.getValue())
                .label(label)
                .url(url)
                .build());
    }

    protected MenuActionItem(MenuActionItemComponentData data) {
        super(data);
    }

    @Override
    public MenuActionItemStyle getStyle() {
        return MenuActionItemStyle.of(this.getData().style());
    }

    @Override
    public MenuActionItem withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    @Override
    public MenuActionItem withCustomId(@Nullable String customId) {
        return this.create(builder -> builder.customId(Possible.ofNullable(customId)));
    }

    @Override
    public MenuActionItem withStyle(MenuActionItemStyle style) {
        return this.create(builder -> builder.style(style.getValue()));
    }

    @Override
    public MenuActionItem withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    @Override
    public MenuActionItem withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.ofNullable(description)));
    }

    @Override
    public MenuActionItem withEmoji(@Nullable Emoji emoji) {
        return this.create(builder -> builder.emoji(Possible.ofNullable(emoji).map(Emoji::asEmojiData)));
    }

    @Override
    public MenuActionItem withUrl(@Nullable String url) {
        return this.create(builder -> builder.url(Possible.ofNullable(url)));
    }

    @Override
    public MenuActionItem withDisabled() {
        return this.withDisabled(true);
    }

    @Override
    public MenuActionItem withDisabled(boolean disabled) {
        return this.create(builder -> builder.disabled(disabled));
    }

    private MenuActionItem create(Consumer<ImmutableMenuActionItemComponentData.Builder> builderConsumer) {
        ImmutableMenuActionItemComponentData.Builder dataBuilder =
                MenuActionItemComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new MenuActionItem(dataBuilder.build());
    }
}
