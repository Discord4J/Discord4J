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

import discord4j.core.object.component.attribute.ICanHaveLabel;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.kind.DataHolder;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.OverflowMenuGroupData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Represent an Overflow Menu Group
 *
 * @see <a href="https://docs.discord.com/developers/components/reference#overflow-menu-overflow-menu-group-structure">OverflowMenuGroup</a>
 */
public class OverflowMenuGroup
        implements DataHolder<OverflowMenuGroupData>,
        IMutable<OverflowMenuGroup, OverflowMenuGroupData.Builder>,
        ICanHaveLabel<OverflowMenuGroup, OverflowMenuGroupData.Builder> {

    public static OverflowMenuGroup of(OverflowMenuGroupData data) {
        return new OverflowMenuGroup(data);
    }

    /**
     * Create a new OverflowMenuGroup
     *
     * @param label The label of the OverflowMenuGroup
     * @param items The items contained in the OverflowMenuGroup
     * @return A new OverflowMenuGroup
     */
    public static OverflowMenuGroup of(String label, MenuActionItem<?>... items) {
        return new OverflowMenuGroup(OverflowMenuGroupData.builder()
                .label(label)
                .components(ComponentUtil.unwrapC(items))
                .build());
    }

    /**
     * Create a new OverflowMenuGroup
     *
     * @param label The label of the OverflowMenuGroup
     * @param items The items contained in the OverflowMenuGroup
     * @return A new OverflowMenuGroup
     */
    public static OverflowMenuGroup of(String label, List<MenuActionItem<?>> items) {
        return new OverflowMenuGroup(OverflowMenuGroupData.builder()
                .label(label)
                .components(ComponentUtil.unwrapC(items))
                .build());
    }

    private final OverflowMenuGroupData data;

    protected OverflowMenuGroup(OverflowMenuGroupData data) {
        this.data = data;
    }

    @Override
    public OverflowMenuGroupData getData() {
        return this.data;
    }

    /**
     * Get the items of this group
     *
     * @return A {@link List} containing the items of this group
     */
    public List<MenuActionItem<?>> getItems() {
        return this.data.components()
                .stream()
                .map(MenuActionItem::of)
                .collect(Collectors.toList());
    }

    /**
     * Create a new OverflowMenuGroup from this one, with the given items
     *
     * @param items The items contained in the OverflowMenuGroup
     * @return A new OverflowMenuGroup based on this one
     */
    public OverflowMenuGroup withItems(List<MenuActionItem<?>> items) {
        return this.mutate(builder -> builder.components(ComponentUtil.unwrapC(items)));
    }

    /**
     * Create a new OverflowMenuGroup from this one, with the given items
     *
     * @param items The items contained in the OverflowMenuGroup
     * @return A new OverflowMenuGroup based on this one
     */
    public OverflowMenuGroup withItems(MenuActionItem<?>... items) {
        return this.mutate(builder -> builder.components(ComponentUtil.unwrapC(items)));
    }

    /**
     * Create a new OverflowMenuGroup from this one, with the given items added
     *
     * @param itemsToAdd The items to add in the OverflowMenuGroup
     * @return A new OverflowMenuGroup based on this one
     */
    public OverflowMenuGroup withAddedItems(List<MenuActionItem<?>> itemsToAdd) {
        List<MenuActionItem<?>> newItems = new ArrayList<>(this.getItems());
        newItems.addAll(itemsToAdd);
        return this.mutate(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    /**
     * Create a new OverflowMenuGroup from this one, with the given items added
     *
     * @param itemsToAdd The items to add in the OverflowMenuGroup
     * @return A new OverflowMenuGroup based on this one
     */
    public OverflowMenuGroup withAddedItems(MenuActionItem<?>... itemsToAdd) {
        List<MenuActionItem<?>> newItems = new ArrayList<>(this.getItems());
        newItems.addAll(Arrays.asList(itemsToAdd));
        return this.mutate(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    /**
     * Create a new OverflowMenuGroup from this one, with the given items removed
     *
     * @param itemsToRemove The items to remove in the OverflowMenuGroup
     * @return A new OverflowMenuGroup based on this one
     */
    public OverflowMenuGroup withRemovedItems(List<MenuActionItem<?>> itemsToRemove) {
        List<MenuActionItem<?>> newItems = new ArrayList<>(this.getItems());
        newItems.removeAll(itemsToRemove);
        return this.mutate(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    /**
     * Create a new OverflowMenuGroup from this one, with the given items removed
     *
     * @param itemsToRemove The items to remove in the OverflowMenuGroup
     * @return A new OverflowMenuGroup based on this one
     */
    public OverflowMenuGroup withRemovedItems(MenuActionItem<?>... itemsToRemove) {
        List<MenuActionItem<?>> newItems = new ArrayList<>(this.getItems());
        newItems.removeAll(Arrays.asList(itemsToRemove));
        return this.mutate(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    @Override
    public OverflowMenuGroup mutate(Consumer<OverflowMenuGroupData.Builder> builderConsumer) {
        OverflowMenuGroupData.Builder dataBuilder = OverflowMenuGroupData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new OverflowMenuGroup(dataBuilder.build());
    }

}
