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

import discord4j.core.object.component.attribute.ICanHaveCustomId;
import discord4j.core.object.component.attribute.ICanHaveEmoji;
import discord4j.core.object.component.attribute.ICanHaveLabel;
import discord4j.core.object.component.attribute.IHasStyle;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.Button;
import discord4j.core.object.component.impl.data.ButtonStyle;
import discord4j.core.object.component.kind.ActionComponent;
import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.ButtonComponentData;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

/**
 * Represents a button with a style of PRIMARY, SECONDARY, SUCCESS, or DANGER.
 * These buttons require a customId and will trigger an interaction when clicked.
 */
public class ActionButton
        extends Button
        implements IMutable<ActionButton, ButtonComponentData.Builder>, ActionComponent, ICanHaveCustomId, IHasStyle<ButtonStyle>, ICanHaveLabel, ICanHaveEmoji {

    public static ActionButton primary(String customId) {
        return new ActionButton(ButtonStyle.PRIMARY, customId);
    }

    public static ActionButton secondary(String customId) {
        return new ActionButton(ButtonStyle.SECONDARY, customId);
    }

    public static ActionButton success(String customId) {
        return new ActionButton(ButtonStyle.SUCCESS, customId);
    }

    public static ActionButton danger(String customId) {
        return new ActionButton(ButtonStyle.DANGER, customId);
    }

    public static ActionButton of(ButtonComponentData data) {
        return new ActionButton(data);
    }

    private ActionButton(ButtonStyle style, String customId) {
        this(ButtonComponentData.builder()
                .style(style.getValue())
                .customId(customId)
                .build());
    }

    protected ActionButton(ButtonComponentData data) {
        super(data);
    }

    @Override
    public ActionButton withStyle(ButtonStyle style) {
        return this.create(builder -> builder.style(style.getValue()));
    }

    @Override
    public ActionButton withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(componentId));
    }

    @Override
    public ActionButton withCustomId(String customId) {
        return this.create(builder -> builder.customId(customId));
    }

    @Override
    public ActionButton withEmoji(Emoji emoji) {
        return this.create(builder -> builder.emoji(emoji.asEmojiData()));
    }

    @Override
    public ActionButton withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    @Override
    public ActionButton withDisabled() {
        return this.withDisabled(true);
    }

    @Override
    public ActionButton withDisabled(boolean disabled) {
        return this.create(builder -> builder.disabled(disabled));
    }

    @Override
    public ActionButton mutate(Consumer<ButtonComponentData.Builder> builderMutator) {
        ButtonComponentData.Builder dataBuilder = ButtonComponentData.builder().from(this.getData());
        builderMutator.accept(dataBuilder);
        return new ActionButton(dataBuilder.build());
    }
}
