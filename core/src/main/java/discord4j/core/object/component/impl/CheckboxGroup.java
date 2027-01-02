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
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IHasCustomId;
import discord4j.core.object.component.attribute.IHasValuesInInteractions;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.option.CheckboxGroupOption;
import discord4j.core.object.component.usage.ICanBeUsedInLabelComponent;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.CheckboxGroupComponentData;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Represent a checkbox group component
 *
 * @see <a href="https://docs.discord.com/developers/components/reference#checkbox-group">CheckboxGroup</a>
 */
public class CheckboxGroup
        extends Component<CheckboxGroupComponentData>
        implements ICanBeUsedInLabelComponent,
        IMutable<CheckboxGroup, CheckboxGroupComponentData.Builder>,
        IHasCustomId<CheckboxGroup, CheckboxGroupComponentData.Builder>,
        ICanBeRequired<CheckboxGroup, CheckboxGroupComponentData.Builder>,
        ICanHaveRangedValueCount<CheckboxGroup, CheckboxGroupComponentData.Builder>,
        IHasComponentId<CheckboxGroup, CheckboxGroupComponentData.Builder>,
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

    /**
     * Get the options of this group
     *
     * @return A {@link List} containing the options
     */
    public List<CheckboxGroupOption> getOptions() {
        return this.getData()
                .options()
                .stream()
                .map(CheckboxGroupOption::of)
                .collect(Collectors.toList());
    }

    /**
     * Create a copy of this group with new options
     *
     * @param options The new options
     * @return A copy of this group
     */
    public CheckboxGroup withOptions(List<CheckboxGroupOption> options) {
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    /**
     * Create a copy of this group with new options
     *
     * @param options The new options
     * @return A copy of this group
     */
    public CheckboxGroup withOptions(CheckboxGroupOption... options) {
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    /**
     * Create a copy of this group with added options
     *
     * @param optionsToAdd The options to add
     * @return A copy of this group
     */
    public CheckboxGroup withAddedOptions(List<CheckboxGroupOption> optionsToAdd) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.addAll(optionsToAdd);
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    /**
     * Create a copy of this group with added options
     *
     * @param optionsToAdd The options to add
     * @return A copy of this group
     */
    public CheckboxGroup withAddedOptions(CheckboxGroupOption... optionsToAdd) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.addAll(Arrays.asList(optionsToAdd));
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    /**
     * Create a copy of this group with removed options
     *
     * @param optionsToRemove The options to remove
     * @return A copy of this group
     */
    public CheckboxGroup withRemovedOptions(List<CheckboxGroupOption> optionsToRemove) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.removeAll(optionsToRemove);
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    /**
     * Create a copy of this group with removed options
     *
     * @param optionsToRemove The options to remove
     * @return A copy of this group
     */
    public CheckboxGroup withRemovedOptions(CheckboxGroupOption... optionsToRemove) {
        List<CheckboxGroupOption> options = new ArrayList<>(this.getOptions());
        options.removeAll(Arrays.asList(optionsToRemove));
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    @Override
    public CheckboxGroup mutate(Consumer<CheckboxGroupComponentData.Builder> builderConsumer) {
        CheckboxGroupComponentData.Builder dataBuilder = CheckboxGroupComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new CheckboxGroup(dataBuilder.build());
    }
}
