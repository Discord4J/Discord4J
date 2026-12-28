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
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class OverflowMenuGroup implements DataHolder<OverflowMenuGroupData>,
        IMutable<OverflowMenuGroup, OverflowMenuGroupData.Builder>, ICanHaveLabel {

    public static OverflowMenuGroup of(OverflowMenuGroupData data) {
        return new OverflowMenuGroup(data);
    }

    public static OverflowMenuGroup of(String label, MenuActionItem... items) {
        return new OverflowMenuGroup(OverflowMenuGroupData.builder()
                .label(label)
                .components(ComponentUtil.unwrapC(items))
                .build());
    }

    public static OverflowMenuGroup of(String label, List<MenuActionItem> items) {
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

    public List<MenuActionItem> getItems() {
        return this.data.components()
                .stream()
                .map(MenuActionItem::of)
                .collect(Collectors.toList());
    }

    @Override
    public OverflowMenuGroup withLabel(@Nullable String label) {
        return this.create(builder -> builder.label(Possible.ofNullable(label)));
    }

    public OverflowMenuGroup withItems(List<MenuActionItem> items) {
        return this.create(builder -> builder.components(ComponentUtil.unwrapC(items)));
    }

    public OverflowMenuGroup withItems(MenuActionItem... items) {
        return this.create(builder -> builder.components(ComponentUtil.unwrapC(items)));
    }

    public OverflowMenuGroup withAddedItems(List<MenuActionItem> itemsToAdd) {
        List<MenuActionItem> newItems = new ArrayList<>(this.getItems());
        newItems.addAll(itemsToAdd);
        return this.create(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    public OverflowMenuGroup withAddedItems(MenuActionItem... itemsToAdd) {
        List<MenuActionItem> newItems = new ArrayList<>(this.getItems());
        newItems.addAll(Arrays.asList(itemsToAdd));
        return this.create(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    public OverflowMenuGroup withRemovedItems(List<MenuActionItem> itemsToRemove) {
        List<MenuActionItem> newItems = new ArrayList<>(this.getItems());
        newItems.removeAll(itemsToRemove);
        return this.create(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    public OverflowMenuGroup withRemovedItems(MenuActionItem... itemsToRemove) {
        List<MenuActionItem> newItems = new ArrayList<>(this.getItems());
        newItems.removeAll(Arrays.asList(itemsToRemove));
        return this.create(builder -> builder.components(ComponentUtil.unwrapC(newItems)));
    }

    @Override
    public OverflowMenuGroup mutate(Consumer<OverflowMenuGroupData.Builder> builderConsumer) {
        OverflowMenuGroupData.Builder dataBuilder = OverflowMenuGroupData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new OverflowMenuGroup(dataBuilder.build());
    }

}
