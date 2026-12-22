package discord4j.core.object.component.impl.item;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.kind.BaseComponent;
import discord4j.core.object.component.kind.LayoutComponent;
import discord4j.core.object.component.usage.ICanBeUsedInCollapsibleComponent;
import discord4j.discordjson.json.component.CollapsibleItemData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Represent an item inside a {@link discord4j.core.object.component.impl.layout.Collapsible}
 *
 * @see
 * <a href="https://docs.discord.com/developers/components/reference#collapsible-collapsible-item-structure">Collapsible item</a>
 */
public class CollapsibleItem {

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
                .components(Arrays.stream(components).map(BaseComponent::getData).collect(Collectors.toList()))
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
                .components(components.stream().map(BaseComponent::getData).collect(Collectors.toList()))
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
        return new CollapsibleItem(CollapsibleItemData.builder().from(this.data).label(label).build());
    }

    /**
     * Build a {@link CollapsibleItem} from the current with a new description
     *
     * @param description The description of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withDescription(@Nullable String description) {
        return new CollapsibleItem(CollapsibleItemData.builder().from(this.data).description(Possible.ofNullable(description)).build());
    }

    /**
     * Build a {@link CollapsibleItem} from the current with a new expanded state
     *
     * @param expanded The default expanded state of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withExpanded(boolean expanded) {
        return new CollapsibleItem(CollapsibleItemData.builder().from(this.data).expanded(expanded).build());
    }

    /**
     * Build a {@link CollapsibleItem} from the current with new components
     *
     * @param components The components of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withComponents(ICanBeUsedInCollapsibleComponent... components) {
        return new CollapsibleItem(CollapsibleItemData.builder()
                .from(this.data)
                .components(Arrays.stream(components).map(BaseComponent::getData).collect(Collectors.toList()))
                .build());
    }

    /**
     * Build a {@link CollapsibleItem} from the current with new components
     *
     * @param components The components of the new item
     * @return A new {@link CollapsibleItem}
     */
    public CollapsibleItem withComponents(List<? extends ICanBeUsedInCollapsibleComponent> components) {
        return new CollapsibleItem(CollapsibleItemData.builder()
                .from(this.data)
                .components(components.stream().map(BaseComponent::getData).collect(Collectors.toList()))
                .build());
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
        return new CollapsibleItem(CollapsibleItemData.builder()
                .from(this.data)
                .components(components.stream().map(BaseComponent::getData).collect(Collectors.toList()))
                .build());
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
        return new CollapsibleItem(CollapsibleItemData.builder()
                .from(this.data)
                .components(components.stream().map(BaseComponent::getData).collect(Collectors.toList()))
                .build());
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
        return new CollapsibleItem(CollapsibleItemData.builder()
                .from(this.data)
                .components(components.stream().map(BaseComponent::getData).collect(Collectors.toList()))
                .build());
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
        return new CollapsibleItem(CollapsibleItemData.builder()
                .from(this.data)
                .components(components.stream().map(BaseComponent::getData).collect(Collectors.toList()))
                .build());
    }

    /**
     * Get the item label
     *
     * @return The item label
     */
    public String getLabel() {
        return this.data.label();
    }

    /**
     * Get the item description, if present
     *
     * @return An {@link Optional} containing the item description if present, or an empty {@link Optional}
     */
    public Optional<String> getDescription() {
        return this.data.description().toOptional();
    }

    /**
     * Get if this item is expanded by default
     *
     * @return If this item is expanded by default
     */
    public boolean isExpanded() {
        return this.data.expanded().toOptional().orElse(false);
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
}
