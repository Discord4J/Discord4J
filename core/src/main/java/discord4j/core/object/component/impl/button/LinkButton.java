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
package discord4j.core.object.component.impl.button;

import discord4j.core.object.component.attribute.ICanHaveEmoji;
import discord4j.core.object.component.attribute.ICanHaveLabel;
import discord4j.core.object.component.attribute.ICanHaveUrl;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.Button;
import discord4j.core.object.component.impl.data.ButtonStyle;
import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.ButtonComponentData;

import java.util.function.Consumer;

/**
 * Represents a button with a style of LINK.
 */
public class LinkButton
        extends Button
        implements IMutable<LinkButton, ButtonComponentData.Builder>, ICanHaveLabel, ICanHaveEmoji, ICanHaveUrl {

    public static LinkButton of(String url) {
        return new LinkButton(url);
    }

    private LinkButton(String url) {
        this(ButtonComponentData.builder()
                .style(ButtonStyle.LINK.getValue())
                .url(url)
                .build());
    }

    public LinkButton(ButtonComponentData data) {
        super(data);
    }

    @Override
    public LinkButton withComponentId(Integer componentId) {
        return this.create(builder -> builder.id(componentId));
    }

    @Override
    public LinkButton withUrl(String url) {
        return this.create(builder -> builder.url(url));
    }

    @Override
    public LinkButton withEmoji(Emoji emoji) {
        return this.create(builder -> builder.emoji(emoji.asEmojiData()));
    }

    @Override
    public LinkButton withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    @Override
    public LinkButton withDisabled() {
        return this.withDisabled(true);
    }

    @Override
    public LinkButton withDisabled(boolean disabled) {
        return this.create(builder -> builder.disabled(disabled));
    }

    @Override
    public LinkButton withStyle(ButtonStyle style) {
        throw new UnsupportedOperationException();
    }

    @Override
    public LinkButton mutate(Consumer<ButtonComponentData.Builder> builderMutator) {
        ButtonComponentData.Builder dataBuilder = ButtonComponentData.builder().from(this.getData());
        builderMutator.accept(dataBuilder);
        return new LinkButton(dataBuilder.build());
    }
}
