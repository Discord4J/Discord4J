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
package discord4j.core.object.component.impl;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.item.OverflowMenuGroup;
import discord4j.core.object.component.usage.ICanBeUsedAsAccessoryComponent;
import discord4j.core.object.component.usage.ICanBeUsedInActionRowComponent;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.OverflowMenuComponentData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class OverflowMenu extends Component<OverflowMenuComponentData>
        implements ICanBeUsedInActionRowComponent, ICanBeUsedAsAccessoryComponent,
        IMutable<OverflowMenu, OverflowMenuComponentData.Builder>,
        IHasComponentId<OverflowMenu, OverflowMenuComponentData.Builder> {

    public static OverflowMenu of(OverflowMenuComponentData data) {
        return new OverflowMenu(data);
    }

    public static OverflowMenu of(OverflowMenuGroup... groups) {
        return new OverflowMenu(OverflowMenuComponentData.builder()
                .groups(ComponentUtil.unwrap(groups))
                .build());
    }

    public static OverflowMenu of(List<OverflowMenuGroup> groups) {
        return new OverflowMenu(OverflowMenuComponentData.builder()
                .groups(ComponentUtil.unwrap(groups))
                .build());
    }

    public static OverflowMenu of(int componentId, OverflowMenuGroup... groups) {
        return new OverflowMenu(OverflowMenuComponentData.builder()
                .id(componentId)
                .groups(ComponentUtil.unwrap(groups))
                .build());
    }

    public static OverflowMenu of(int componentId, List<OverflowMenuGroup> groups) {
        return new OverflowMenu(OverflowMenuComponentData.builder()
                .id(componentId)
                .groups(ComponentUtil.unwrap(groups))
                .build());
    }

    protected OverflowMenu(OverflowMenuComponentData data) {
        super(data);
    }

    public List<OverflowMenuGroup> getGroups() {
        return this.getData()
                .groups()
                .stream()
                .map(OverflowMenuGroup::of)
                .collect(Collectors.toList());
    }

    public OverflowMenu withGroups(List<OverflowMenuGroup> groups) {
        return this.mutate(builder -> builder.groups(ComponentUtil.unwrap(groups)));
    }

    public OverflowMenu withGroups(OverflowMenuGroup... groups) {
        return this.mutate(builder -> builder.groups(ComponentUtil.unwrap(groups)));
    }

    public OverflowMenu withAddedGroups(List<OverflowMenuGroup> groupsToAdd) {
        List<OverflowMenuGroup> newGroups = new ArrayList<>(this.getGroups());
        newGroups.addAll(groupsToAdd);
        return this.mutate(builder -> builder.groups(ComponentUtil.unwrap(newGroups)));
    }

    public OverflowMenu withAddedGroups(OverflowMenuGroup... groupsToAdd) {
        List<OverflowMenuGroup> newGroups = new ArrayList<>(this.getGroups());
        newGroups.addAll(Arrays.asList(groupsToAdd));
        return this.mutate(builder -> builder.groups(ComponentUtil.unwrap(newGroups)));
    }

    public OverflowMenu withRemovedGroups(List<OverflowMenuGroup> groupsToRemove) {
        List<OverflowMenuGroup> newGroups = new ArrayList<>(this.getGroups());
        newGroups.removeAll(groupsToRemove);
        return this.mutate(builder -> builder.groups(ComponentUtil.unwrap(newGroups)));
    }

    public OverflowMenu withRemovedGroups(OverflowMenuGroup... groupsToRemove) {
        List<OverflowMenuGroup> newGroups = new ArrayList<>(this.getGroups());
        newGroups.removeAll(Arrays.asList(groupsToRemove));
        return this.mutate(builder -> builder.groups(ComponentUtil.unwrap(newGroups)));
    }

    @Override
    public OverflowMenu mutate(Consumer<OverflowMenuComponentData.Builder> builderConsumer) {
        OverflowMenuComponentData.Builder dataBuilder = OverflowMenuComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new OverflowMenu(dataBuilder.build());
    }
}
