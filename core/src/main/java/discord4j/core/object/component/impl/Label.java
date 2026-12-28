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
import discord4j.core.object.component.attribute.ICanHaveDescription;
import discord4j.core.object.component.attribute.IHasLabel;
import discord4j.core.object.component.kind.LayoutComponent;
import discord4j.core.object.component.kind.TopLevelModalComponent;
import discord4j.core.object.component.usage.ICanBeUsedInLabelComponent;
import discord4j.discordjson.json.component.ImmutableLabelComponentData;
import discord4j.discordjson.json.component.LabelComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class Label
        extends Component<LabelComponentData>
        implements TopLevelModalComponent, IHasLabel, ICanHaveDescription {

    /**
     * Creates a {@link Label} with the given component.
     *
     * @param component The component of the label.
     * @return A {@link Label} containing the given components.
     */
    public static Label of(String label, ICanBeUsedInLabelComponent component) {
        return new Label(null, label, null, component);
    }

    /**
     * Creates a {@link Label} with the given component.
     *
     * @param component   The component of the label.
     * @param description The description of the label.
     * @return A {@link Label} containing the given components.
     */
    public static Label of(String label, String description, ICanBeUsedInLabelComponent component) {
        return new Label(null, label, description, component);
    }

    /**
     * Creates a {@link Label} with the given component.
     *
     * @param component The component of the label.
     * @return A {@link Label} containing the given components.
     */
    public static Label of(int componentId, String label, ICanBeUsedInLabelComponent component) {
        return new Label(componentId, label, null, component);
    }

    /**
     * Creates a {@link Label} with the given component.
     *
     * @param component   The component of the label.
     * @param description The description of the label.
     * @return A {@link Label} containing the given components.
     */
    public static Label of(int componentId, String label, String description, ICanBeUsedInLabelComponent component) {
        return new Label(componentId, label, description, component);
    }

    public static Label of(LabelComponentData data) {
        return new Label(data);
    }

    protected Label(@Nullable Integer componentId, String label, @Nullable String description,
                    ICanBeUsedInLabelComponent component) {
        this(
                LabelComponentData.builder()
                        .id(Possible.ofNullable(componentId))
                        .label(label)
                        .component((component).getData())
                        .description(Possible.ofNullable(description))
                        .build()
        );
    }

    private Label(LabelComponentData data) {
        super(data);
    }

    /**
     * Get the component of this {@link LayoutComponent}
     *
     * @return The component of this component
     */
    public Component<?> getComponent() {
        return Component.fromData(this.getData().component());
    }

    @Override
    public Label withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    /**
     * Create a new {@link Label} instance from {@code this}, using a given component.
     *
     * @param component the child component to be replaced
     * @return a {@link Label} containing the new component
     */
    public Label withComponent(ICanBeUsedInLabelComponent component) {
        return this.create(builder -> builder.component(component.getData()));
    }

    @Override
    public Label withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.ofNullable(description)));
    }

    @Override
    public Label withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    private Label create(Consumer<ImmutableLabelComponentData.Builder> builderConsumer) {
        ImmutableLabelComponentData.Builder dataBuilder = LabelComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new Label(dataBuilder.build());
    }
}
