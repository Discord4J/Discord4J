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
import discord4j.core.object.component.attribute.ICanBeRequired;
import discord4j.core.object.component.attribute.ICanHaveRangedValueCount;
import discord4j.core.object.component.attribute.IHasCustomId;
import discord4j.core.object.component.attribute.IHasValuesInInteractions;
import discord4j.core.object.component.impl.option.CheckboxGroupOption;
import discord4j.core.object.component.usage.ICanBeUsedInLabelComponent;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.CheckboxGroupComponentData;
import discord4j.discordjson.json.component.ImmutableCheckboxGroupComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class CheckboxGroup
        extends Component<CheckboxGroupComponentData>
        implements ICanBeUsedInLabelComponent, IHasCustomId, ICanBeRequired, ICanHaveRangedValueCount,
        IHasValuesInInteractions {

    /**
     * Creates a checkbox group.
     *
     * @param customId A developer-defined identifier for the checkbox group.
     * @param options  The options that can be selected in the checkbox group.
     * @return A checkbox group with the given data.
     */
    public static CheckboxGroup of(String customId, List<CheckboxGroupOption> options) {
        return new CheckboxGroup(CheckboxGroupComponentData.builder()
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    /**
     * Creates a checkbox group.
     *
     * @param customId A developer-defined identifier for the checkbox group.
     * @param options  The options that can be selected in the checkbox group.
     * @return A checkbox group with the given data.
     */
    public static CheckboxGroup of(String customId, CheckboxGroupOption... options) {
        return new CheckboxGroup(CheckboxGroupComponentData.builder()
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    /**
     * Creates a checkbox group.
     *
     * @param componentId The componentId
     * @param customId A developer-defined identifier for the checkbox group.
     * @param options  The options that can be selected in the checkbox group.
     * @return A checkbox group with the given data.
     */
    public static CheckboxGroup of(int componentId, String customId, List<CheckboxGroupOption> options) {
        return new CheckboxGroup(CheckboxGroupComponentData.builder()
                .id(componentId)
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    /**
     * Creates a checkbox group.
     *
     * @param componentId The componentId
     * @param customId A developer-defined identifier for the checkbox group.
     * @param options  The options that can be selected in the checkbox group.
     * @return A checkbox group with the given data.
     */
    public static CheckboxGroup of(int componentId, String customId, CheckboxGroupOption... options) {
        return new CheckboxGroup(CheckboxGroupComponentData.builder()
                .id(componentId)
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    public static CheckboxGroup of(CheckboxGroupComponentData data) {
        return new CheckboxGroup(data);
    }

    private CheckboxGroup(CheckboxGroupComponentData data) {
        super(data);
    }

    public List<CheckboxGroupOption> getOptions() {
        return this.getData()
                .options()
                .stream()
                .map(CheckboxGroupOption::of)
                .collect(Collectors.toList());
    }

    /**
     * Creates a new checkbox group with the same data as this one, but with the given minimum values.
     *
     * @param minValues The new minimum values (0-10)
     * @return A new checkbox group with the given minimum values.
     */
    @Override
    public CheckboxGroup withMinValues(int minValues) {
        return this.create(builder -> builder.minValues(minValues));
    }

    /**
     * Creates a new checkbox group with the same data as this one, but with the given maximum values.
     *
     * @param maxValues The new maximum values (1-10)
     * @return A new checkbox group with the given maximum values.
     */
    @Override
    public CheckboxGroup withMaxValues(int maxValues) {
        return this.create(builder -> builder.maxValues(maxValues));
    }

    @Override
    public CheckboxGroup withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    @Override
    public CheckboxGroup withCustomId(String customId) {
        return this.create(builder -> builder.customId(customId));
    }

    /**
     * Creates a new checkbox group with the same data as this one, but with required set to true
     *
     * @return A new required checkbox group with the same data as this one.
     */
    @Override
    public CheckboxGroup withRequired() {
        return this.create(builder -> builder.required(true));
    }

    /**
     * Creates a new checkbox group with the same data as this one, but depending on the value param it may be
     * required or not.
     *
     * @param required True if the checkbox group should be required otherwise False.
     * @return A new possibly required checkbox group with the same data as this one.
     */
    @Override
    public CheckboxGroup withRequired(boolean required) {
        return this.create(builder -> builder.required(required));
    }

    public CheckboxGroup withOptions(List<CheckboxGroupOption> options) {
        return this.create(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public CheckboxGroup withOptions(CheckboxGroupOption... options) {
        return this.create(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public CheckboxGroup withAddedOptions(List<CheckboxGroupOption> optionsToAdd) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.addAll(optionsToAdd);
        return this.create(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public CheckboxGroup withAddedOptions(CheckboxGroupOption... optionsToAdd) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.addAll(Arrays.asList(optionsToAdd));
        return this.create(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public CheckboxGroup withRemovedOptions(List<CheckboxGroupOption> optionsToRemove) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.removeAll(optionsToRemove);
        return this.create(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public CheckboxGroup withRemovedOptions(CheckboxGroupOption... optionsToRemove) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.removeAll(Arrays.asList(optionsToRemove));
        return this.create(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    private CheckboxGroup create(Consumer<ImmutableCheckboxGroupComponentData.Builder> builderConsumer) {
        ImmutableCheckboxGroupComponentData.Builder dataBuilder =
                CheckboxGroupComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new CheckboxGroup(dataBuilder.build());
    }
}
