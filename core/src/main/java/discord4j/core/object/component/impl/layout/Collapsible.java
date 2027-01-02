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
package discord4j.core.object.component.impl.layout;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.item.CollapsibleItem;
import discord4j.core.object.component.kind.BaseComponent;
import discord4j.core.object.component.kind.TopLevelMessageComponent;
import discord4j.core.object.component.usage.ICanBeUsedInContainerComponent;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.CollapsibleComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * A Collapsible message component.
 *
 * @see <a href="https://docs.discord.com/developers/components/reference#collapsible">Collapsible</a>
 * @implNote Due to discord's implementation, this class cannot extends
 * {@link discord4j.core.object.component.kind.LayoutComponent}
 */
public class Collapsible extends Component<CollapsibleComponentData>
        implements TopLevelMessageComponent, ICanBeUsedInContainerComponent,
        IMutable<Collapsible, CollapsibleComponentData.Builder>,
        IHasComponentId<Collapsible, CollapsibleComponentData.Builder> {

    /**
     * Build a {@link Collapsible} from raw data
     *
     * @param data The raw data of the component
     * @return A new {@link Collapsible}
     */
    public static Collapsible of(CollapsibleComponentData data) {
        return new Collapsible(data);
    }

    /**
     * Build a {@link Collapsible} from an array of {@link CollapsibleItem}
     *
     * @param items The items of the component
     * @return A new {@link Collapsible}
     */
    public static Collapsible of(CollapsibleItem... items) {
        return new Collapsible(
                CollapsibleComponentData.builder()
                        .items(ComponentUtil.unwrap(items))
                        .build(),
                Arrays.asList(items)
        );
    }

    /**
     * Build a {@link Collapsible} from a list of {@link CollapsibleItem}
     *
     * @param items The items of the component
     * @return A new {@link Collapsible}
     */
    public static Collapsible of(List<CollapsibleItem> items) {
        return new Collapsible(
                CollapsibleComponentData.builder()
                        .items(ComponentUtil.unwrap(items))
                        .build(),
                items
        );
    }

    /**
     * Build a {@link Collapsible} from an array of {@link CollapsibleItem} and an id
     *
     * @param id The id of the component
     * @param items The items of the component
     * @return A new {@link Collapsible}
     */
    public static Collapsible of(int id, CollapsibleItem... items) {
        return new Collapsible(
                CollapsibleComponentData.builder()
                        .id(id)
                        .items(ComponentUtil.unwrap(items))
                        .build(),
                Arrays.asList(items)
        );
    }

    /**
     * Build a {@link Collapsible} from a list of {@link CollapsibleItem} and an id
     *
     * @param id The id of the component
     * @param items The items of the component
     * @return A new {@link Collapsible}
     */
    public static Collapsible of(int id, List<CollapsibleItem> items) {
        return new Collapsible(
                CollapsibleComponentData.builder()
                        .id(id)
                        .items(ComponentUtil.unwrap(items))
                        .build(),
                items
        );
    }

    private final List<CollapsibleItem> items;

    protected Collapsible(CollapsibleComponentData data) {
        super(data);

        this.items = data.items().stream().map(CollapsibleItem::of).collect(Collectors.toList());
    }

    private Collapsible(CollapsibleComponentData data, List<CollapsibleItem> items) {
        super(data);

        this.items = items;
    }

    /**
     * Build a {@link Collapsible} from the current with a new id
     *
     * @param id The new id
     * @return A new {@link Collapsible}
     */
    @Override
    public Collapsible withComponentId(@Nullable Integer id) {
        return new Collapsible(
                CollapsibleComponentData.builder()
                        .from(this.getData())
                        .id(Possible.ofNullable(id))
                        .build(),
                this.items
        );
    }

    /**
     * Build a {@link Collapsible} from the current with new items
     *
     * @param items The items of the new component
     * @return A new {@link Collapsible}
     */
    public Collapsible withItems(CollapsibleItem... items) {
        return new Collapsible(
                CollapsibleComponentData.builder()
                        .from(this.getData())
                        .items(ComponentUtil.unwrap(items))
                        .build(),
                Arrays.asList(items)
        );
    }

    /**
     * Build a {@link Collapsible} from the current with new items
     *
     * @param items The items of the new component
     * @return A new {@link Collapsible}
     */
    public Collapsible withItems(List<CollapsibleItem> items) {
        return new Collapsible(
                CollapsibleComponentData.builder()
                        .from(this.getData())
                        .items(ComponentUtil.unwrap(items))
                        .build(),
                items
        );
    }

    /**
     * Build a {@link Collapsible} from the current with added items
     *
     * @param itemsToAdd The items added to the new component
     * @return A new {@link Collapsible}
     */
    public Collapsible withAddedItems(CollapsibleItem... itemsToAdd) {
        List<CollapsibleItem> newItems = new ArrayList<>(this.items);
        newItems.addAll(Arrays.asList(itemsToAdd));
        return new Collapsible(CollapsibleComponentData.builder()
                .from(this.getData())
                .items(ComponentUtil.unwrap(newItems))
                .build(),
                newItems
        );
    }

    /**
     * Build a {@link Collapsible} from the current with added items
     *
     * @param itemsToAdd The items added to the new component
     * @return A new {@link Collapsible}
     */
    public Collapsible withAddedItems(List<CollapsibleItem> itemsToAdd) {
        List<CollapsibleItem> newItems = new ArrayList<>(this.items);
        newItems.addAll(itemsToAdd);
        return new Collapsible(CollapsibleComponentData.builder()
                .from(this.getData())
                .items(ComponentUtil.unwrap(newItems))
                .build(),
                newItems
        );
    }

    /**
     * Build a {@link Collapsible} from the current with removed items
     *
     * @param itemsToRemove The items removed to the new component
     * @return A new {@link Collapsible}
     */
    public Collapsible withRemovedItems(CollapsibleItem... itemsToRemove) {
        List<CollapsibleItem> newItems = new ArrayList<>(this.items);
        newItems.removeAll(Arrays.asList(itemsToRemove));
        return new Collapsible(CollapsibleComponentData.builder()
                .from(this.getData())
                .items(ComponentUtil.unwrap(newItems))
                .build(),
                newItems
        );
    }

    /**
     * Build a {@link Collapsible} from the current with removed items
     *
     * @param itemsToRemove The items removed to the new component
     * @return A new {@link Collapsible}
     */
    public Collapsible withRemovedItems(List<CollapsibleItem> itemsToRemove) {
        List<CollapsibleItem> newItems = new ArrayList<>(this.items);
        newItems.addAll(itemsToRemove);
        return new Collapsible(CollapsibleComponentData.builder()
                .from(this.getData())
                .items(ComponentUtil.unwrap(newItems))
                .build(),
                newItems
        );
    }

    /**
     * Get the items of this {@link Collapsible}
     *
     * @return A {@link List} of {@link CollapsibleItem}
     */
    public List<CollapsibleItem> getItems() {
        return this.items;
    }

    /**
     * Get all the children of this {@link Collapsible}: the direct children and all the children of the children...
     *
     * @return All the children of this component
     */
    public List<BaseComponent> getAllChildren() {
        List<BaseComponent> components = new ArrayList<>();

        for (CollapsibleItem item : this.items) {
            components.addAll(item.getAllChildren());
        }

        return components;
    }

    @Override
    public Collapsible mutate(Consumer<CollapsibleComponentData.Builder> builderConsumer) {
        CollapsibleComponentData.Builder dataBuilder = CollapsibleComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new Collapsible(dataBuilder.build());
    }
}
