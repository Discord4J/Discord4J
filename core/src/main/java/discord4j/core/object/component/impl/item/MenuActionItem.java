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
import discord4j.core.object.component.attribute.ICanBeDisabled;
import discord4j.core.object.component.attribute.ICanHaveDescription;
import discord4j.core.object.component.attribute.ICanHaveEmoji;
import discord4j.core.object.component.attribute.ICanHaveUrl;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IHasLabel;
import discord4j.core.object.component.attribute.IHasStyle;
import discord4j.core.object.component.impl.data.MenuActionItemStyle;
import discord4j.core.object.component.impl.item.menu_action.ActionMenuActionItem;
import discord4j.core.object.component.impl.item.menu_action.LinkMenuActionItem;
import discord4j.core.object.component.impl.item.menu_action.UnknownMenuActionItem;
import discord4j.discordjson.json.component.MenuActionItemComponentData;
import reactor.util.Logger;
import reactor.util.Loggers;

/**
 * Represent a MenuActionItem component
 *
 * @see <a href="https://docs.discord.com/developers/components/reference#menu-action-item">MenuActionItem</a>
 */
public abstract class MenuActionItem<I extends MenuActionItem<I>>
        extends Component<MenuActionItemComponentData>
        implements IHasStyle<MenuActionItemStyle>,
        IHasLabel<I, MenuActionItemComponentData.Builder>,
        ICanHaveDescription<I, MenuActionItemComponentData.Builder>,
        ICanHaveEmoji<I, MenuActionItemComponentData.Builder>,
        ICanHaveUrl<I, MenuActionItemComponentData.Builder>,
        ICanBeDisabled<I, MenuActionItemComponentData.Builder>,
        IHasComponentId<I, MenuActionItemComponentData.Builder> {

    private static final Logger LOGGER = Loggers.getLogger(MenuActionItem.class);

    public static MenuActionItem<?> of(MenuActionItemComponentData data) {
        int style = data.style();
        switch (MenuActionItemStyle.of(style)) {
            case DEFAULT:
            case DANGER:
                return ActionMenuActionItem.of(data);
            case LINK:
                return LinkMenuActionItem.of(data);
            default:
                if (MenuActionItem.LOGGER.isWarnEnabled()) {
                    MenuActionItem.LOGGER.warn("Unknown style {} for {}", style, MenuActionItem.class.getName());
                }
                return UnknownMenuActionItem.of(data);
        }
    }

    /**
     * Create a new MenuActionItem with a default style
     *
     * @param customId The custom id of the MenuActionItem
     * @param label The label of the MenuActionItem
     * @return A new MenuActionItem
     */
    public static ActionMenuActionItem ofDefault(String customId, String label) {
        return ActionMenuActionItem.of(MenuActionItemComponentData.builder()
                .style(MenuActionItemStyle.DEFAULT.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    /**
     * Create a new MenuActionItem with a danger style
     *
     * @param customId The custom id of the MenuActionItem
     * @param label The label of the MenuActionItem
     * @return A new MenuActionItem
     */
    public static ActionMenuActionItem ofDanger(String customId, String label) {
        return ActionMenuActionItem.of(MenuActionItemComponentData.builder()
                .style(MenuActionItemStyle.DANGER.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    /**
     * Create a new MenuActionItem with a link style
     *
     * @param label The label of the MenuActionItem
     * @param url The url of the MenuActionItem
     * @return A new MenuActionItem
     */
    public static LinkMenuActionItem ofLink(String label, String url) {
        return LinkMenuActionItem.of(MenuActionItemComponentData.builder()
                .style(MenuActionItemStyle.LINK.getValue())
                .label(label)
                .url(url)
                .build());
    }

    /**
     * Create a new MenuActionItem with a default style
     *
     * @param componentId The component id of the MenuActionItem
     * @param customId The custom id of the MenuActionItem
     * @param label The label of the MenuActionItem
     * @return A new MenuActionItem
     */
    public static ActionMenuActionItem ofDefault(int componentId, String customId, String label) {
        return ActionMenuActionItem.of(MenuActionItemComponentData.builder()
                .id(componentId)
                .style(MenuActionItemStyle.DEFAULT.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    /**
     * Create a new MenuActionItem with a danger style
     *
     * @param componentId The component id of the MenuActionItem
     * @param customId The custom id of the MenuActionItem
     * @param label The label of the MenuActionItem
     * @return A new MenuActionItem
     */
    public static ActionMenuActionItem ofDanger(int componentId, String customId, String label) {
        return ActionMenuActionItem.of(MenuActionItemComponentData.builder()
                .id(componentId)
                .style(MenuActionItemStyle.DANGER.getValue())
                .customId(customId)
                .label(label)
                .build());
    }

    /**
     * Create a new MenuActionItem with a link style
     *
     * @param componentId The component id of the MenuActionItem
     * @param label The label of the MenuActionItem
     * @param url The url of the MenuActionItem
     * @return A new MenuActionItem
     */
    public static LinkMenuActionItem ofLink(int componentId, String label, String url) {
        return LinkMenuActionItem.of(MenuActionItemComponentData.builder()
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
}
