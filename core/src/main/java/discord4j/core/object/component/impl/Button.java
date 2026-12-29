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
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Discord4J.  If not, see <http://www.gnu.org/licenses/>.
 */
package discord4j.core.object.component.impl;

import discord4j.common.util.Snowflake;
import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.IHasStyle;
import discord4j.core.object.component.impl.button.ActionButton;
import discord4j.core.object.component.impl.button.LinkButton;
import discord4j.core.object.component.impl.button.PremiumButton;
import discord4j.core.object.component.impl.button.UnknownButton;
import discord4j.core.object.component.impl.data.ButtonStyle;
import discord4j.core.object.component.usage.ICanBeUsedAsAccessoryComponent;
import discord4j.core.object.component.usage.ICanBeUsedInActionRowComponent;
import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.ButtonComponentData;
import discord4j.discordjson.json.component.ImmutableButtonComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

/**
 * A message button.
 *
 * @see <a href="https://discord.com/developers/docs/components/reference#button">Buttons</a>
 */
public abstract class Button
        extends Component<ButtonComponentData>
        implements ICanBeUsedInActionRowComponent, ICanBeUsedAsAccessoryComponent, IHasStyle<ButtonStyle> {

    /**
     * Creates a {@link ButtonStyle#PRIMARY primary} button.
     *
     * @param customId A developer-defined identifier for the button.
     * @return A button with the given data.
     */
    public static ActionButton primary(String customId) {
        return ActionButton.of(ButtonComponentData.builder()
                .style(ButtonStyle.PRIMARY.getValue())
                .customId(customId)
                .build());
    }

    /**
     * Creates a {@link ButtonStyle#SECONDARY secondary} button.
     *
     * @param customId A developer-defined identifier for the button.
     * @return A button with the given data.
     */
    public static ActionButton secondary(String customId) {
        return ActionButton.of(ButtonComponentData.builder()
                .style(ButtonStyle.SECONDARY.getValue())
                .customId(customId)
                .build());
    }

    /**
     * Creates a {@link ButtonStyle#SUCCESS success} button.
     *
     * @param customId A developer-defined identifier for the button.
     * @return A button with the given data.
     */
    public static ActionButton success(String customId) {
        return ActionButton.of(ButtonComponentData.builder()
                .style(ButtonStyle.SUCCESS.getValue())
                .customId(customId)
                .build());
    }

    /**
     * Creates a {@link ButtonStyle#DANGER danger} button.
     *
     * @param customId A developer-defined identifier for the button.
     * @return A button with the given data.
     */
    public static ActionButton danger(String customId) {
        return ActionButton.of(ButtonComponentData.builder()
                .style(ButtonStyle.DANGER.getValue())
                .customId(customId)
                .build());
    }

    /**
     * Creates a {@link ButtonStyle#LINK link} button.
     *
     * @param url The url to navigate to when clicked.
     * @return A button with the given data.
     */
    public static LinkButton link(String url) {
        return LinkButton.of(ButtonComponentData.builder()
                .style(ButtonStyle.LINK.getValue())
                .url(url)
                .build());
    }

    /**
     * Creates a {@link ButtonStyle#PREMIUM premium} button.
     *
     * @param skuId the associated sku id
     * @return A button with the given data.
     */
    public static PremiumButton premium(Snowflake skuId) {
        return PremiumButton.of(ButtonComponentData.builder()
                .style(ButtonStyle.PREMIUM.getValue())
                .skuId(skuId.asString())
                .build());
    }

    public static Button of(ButtonStyle style) {
        ButtonComponentData data = ButtonComponentData.builder()
                .style(style.getValue())
                .build();

        switch (style) {
            case PRIMARY:
            case SECONDARY:
            case SUCCESS:
            case DANGER:
                return ActionButton.of(data);
            case LINK:
                return LinkButton.of(data);
            case PREMIUM:
                return PremiumButton.of(data);
            default:
                return UnknownButton.of(data);
        }
    }

    public static Button of(Integer componentId, ButtonStyle style, @Nullable String customId, @Nullable Emoji emoji,
                            @Nullable String label, @Nullable String url, @Nullable String skuId) {
        ImmutableButtonComponentData.Builder builder = ButtonComponentData.builder()
                .id(Possible.ofNullable(componentId))
                .style(style.getValue());

        if (customId != null) {
            builder.customId(customId);
        }

        if (emoji != null) {
            builder.emoji(emoji.asEmojiData());
        }

        if (label != null) {
            builder.label(label);
        }

        if (url != null) {
            builder.url(url);
        }

        if (skuId != null) {
            builder.skuId(skuId);
        }

        ButtonComponentData data = builder.build();

        switch (style) {
            case PRIMARY:
            case SECONDARY:
            case SUCCESS:
            case DANGER:
                return ActionButton.of(data);
            case LINK:
                return LinkButton.of(data);
            case PREMIUM:
                return PremiumButton.of(data);
            default:
                return UnknownButton.of(data);
        }
    }

    public static Button of(ButtonComponentData data) {
        switch (ButtonStyle.of(data.style())) {
            case PRIMARY:
            case SECONDARY:
            case SUCCESS:
            case DANGER:
                return ActionButton.of(data);
            case LINK:
                return LinkButton.of(data);
            case PREMIUM:
                return PremiumButton.of(data);
            default:
                return UnknownButton.of(data);
        }
    }

    protected Button(ButtonComponentData data) {
        super(data);
    }

    /**
     * Gets the button's style.
     *
     * @return The button's style.
     */
    @Override
    public ButtonStyle getStyle() {
        return ButtonStyle.of(this.getData().style());
    }
}
