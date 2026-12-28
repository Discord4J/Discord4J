package discord4j.core.object.component.impl.item;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.ICanBeExpanded;
import discord4j.core.object.component.attribute.ICanHaveDescription;
import discord4j.core.object.component.attribute.IHasChildsComponent;
import discord4j.core.object.component.attribute.IHasLabel;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.kind.BaseComponent;
import discord4j.core.object.component.kind.DataHolder;
import discord4j.core.object.component.kind.LayoutComponent;
import discord4j.core.object.component.usage.ICanBeUsedInCollapsibleComponent;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.CollapsibleItemData;
import discord4j.discordjson.json.component.ImmutableCollapsibleItemData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Represent an item inside a {@link discord4j.core.object.component.impl.layout.Collapsible}
 *
 * @see
 * <a href="https://docs.discord.com/developers/components/reference#collapsible-collapsible-item-structure">Collapsible item</a>
 */
public class CollapsibleItem implements DataHolder<CollapsibleItemData>, IMutable<CollapsibleItem, CollapsibleItemData.Builder>,
        IHasLabel, ICanHaveDescription, IHasChildsComponent, ICanBeExpanded {

    /**
     * Build a {@link CollapsibleItem} from raw data
     *
     * @param data The raw data of the item
     * @return A new {@link CollapsibleItem}
     */
    public static CollapsibleItem of(CollapsibleItemData data) {
        return new CollapsibleItem(data);
    }

    /**
     * Build a {@link CollapsibleItem} with the given label and components
     *
     * @param label The label of the item
     * @param components The components in the item
     * @return A new {@link CollapsibleItem}
     */
    public static CollapsibleItem of(String label, ICanBeUsedInCollapsibleComponent... components) {
        return new CollapsibleItem(CollapsibleItemData.builder()
                .label(label)
                .components(ComponentUtil.unwrap(components))
                .build());
    }

    /**
     * Build a {@link CollapsibleItem} with the given label and components
     *
     * @param label The label of the item
     * @param components The components in the item
     * @return A new {@link CollapsibleItem}
     */
    public static CollapsibleItem of(String label, List<? extends ICanBeUsedInCollapsibleComponent> components) {
        return new CollapsibleItem(CollapsibleItemData.builder()
                .label(label)
                .components(ComponentUtil.unwrap(components))
                .build());
    }

    private final CollapsibleItemData data;

    protected CollapsibleItem(CollapsibleItemData data) {
        this.data = data;
    }

    /**
     * Get the raw data of this item
     *
     * @return The raw data of this item
     */
    @Override
    public CollapsibleItemData getData() {
        return this.data;
    }

    /**
     * Build a {@link CollapsibleItem} from the current with a new label
     *
     * @param label The label of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with a new description
     *
     * @param description The description of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.ofNullable(description)));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with a new expanded state
     *
     * @return A new {@link CollapsibleItem}
     */
    @Override
    public CollapsibleItem withExpanded() {
        return this.create(builder -> builder.expanded(true));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with a new expanded state
     *
     * @param expanded The default expanded state of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withExpanded(boolean expanded) {
        return this.create(builder -> builder.expanded(expanded));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with new components
     *
     * @param components The components of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withComponents(ICanBeUsedInCollapsibleComponent... components) {
        return this.create(builder -> builder.components(ComponentUtil.unwrap(components)));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with new components
     *
     * @param components The components of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withComponents(List<? extends ICanBeUsedInCollapsibleComponent> components) {
        return this.create(builder -> builder.components(ComponentUtil.unwrap(components)));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with added components
     *
     * @param componentsToAdd The components to add to the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withAddedComponents(ICanBeUsedInCollapsibleComponent... componentsToAdd) {
        List<BaseComponent> components = new ArrayList<>(this.getChildren());
        components.addAll(Arrays.asList(componentsToAdd));
        return this.create(builder -> builder.components(ComponentUtil.unwrap(components)));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with added components
     *
     * @param componentsToAdd The components to add to the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withAddedComponents(List<? extends ICanBeUsedInCollapsibleComponent> componentsToAdd) {
        List<BaseComponent> components = new ArrayList<>(this.getChildren());
        components.addAll(componentsToAdd);
        return this.create(builder -> builder.components(ComponentUtil.unwrap(components)));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with removeed components
     *
     * @param componentsToRemove The components to remove to the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withRemovedComponents(ICanBeUsedInCollapsibleComponent... componentsToRemove) {
        List<BaseComponent> components = new ArrayList<>(this.getChildren());
        components.removeAll(Arrays.asList(componentsToRemove));
        return this.create(builder -> builder.components(ComponentUtil.unwrap(components)));
    }

    /**
     * Build a {@link CollapsibleItem} from the current with removeed components
     *
     * @param componentsToRemove The components to remove to the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withRemovedComponents(List<? extends ICanBeUsedInCollapsibleComponent> componentsToRemove) {
        List<BaseComponent> components = new ArrayList<>(this.getChildren());
        components.removeAll(componentsToRemove);
        return this.create(builder -> builder.components(ComponentUtil.unwrap(components)));
    }

    /**
     * Get the direct children of this {@link CollapsibleItem}
     *
     * @return The direct children of this component
     */
    public List<Component<?>> getChildren() {
        return this.getData()
                .components()
                .stream()
                .map(Component::fromData)
                .collect(Collectors.toList());
    }

    /**
     * Get all the children of this {@link CollapsibleItem}: the direct children and all the children of the children...
     *
     * @return All the children of this component
     */
    public List<BaseComponent> getAllChildren() {
        List<BaseComponent> components = new ArrayList<>();

        for (Component<?> child : this.getChildren()) {
            if (child instanceof LayoutComponent) {
                components.addAll(((LayoutComponent<?>) child).getAllChildren());
            }

            components.add(child);
        }

        return components;
    }

    @Override
    public CollapsibleItem mutate(Consumer<CollapsibleItemData.Builder> builderConsumer) {
        CollapsibleItemData.Builder dataBuilder = CollapsibleItemData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new CollapsibleItem(dataBuilder.build());
    }
}
