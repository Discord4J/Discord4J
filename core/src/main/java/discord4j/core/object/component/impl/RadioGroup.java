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
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IHasCustomId;
import discord4j.core.object.component.attribute.IHasValueInInteractions;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.option.RadioGroupOption;
import discord4j.core.object.component.usage.ICanBeUsedInLabelComponent;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.RadioGroupComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class RadioGroup
        extends Component<RadioGroupComponentData>
        implements ICanBeUsedInLabelComponent,
        IMutable<RadioGroup, RadioGroupComponentData.Builder>,
        IHasCustomId<RadioGroup, RadioGroupComponentData.Builder>,
        ICanBeRequired<RadioGroup, RadioGroupComponentData.Builder>,
        IHasComponentId<RadioGroup, RadioGroupComponentData.Builder>,
        IHasValueInInteractions {

    /**
     * Creates a radio group.
     *
     * @param customId A developer-defined identifier for the radio group.
     * @param options  The options that can be selected in the radio group.
     * @return A radio group with the given data.
     */
    public static RadioGroup of(String customId, List<RadioGroupOption> options) {
        return new RadioGroup(RadioGroupComponentData.builder()
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    /**
     * Creates a radio group.
     *
     * @param customId A developer-defined identifier for the radio group.
     * @param options  The options that can be selected in the radio group.
     * @return A radio group with the given data.
     */
    public static RadioGroup of(String customId, RadioGroupOption... options) {
        return new RadioGroup(RadioGroupComponentData.builder()
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    /**
     * Creates a radio group.
     *
     * @param componentId The component id
     * @param customId A developer-defined identifier for the radio group.
     * @param options  The options that can be selected in the radio group.
     * @return A radio group with the given data.
     */
    public static RadioGroup of(int componentId, String customId, List<RadioGroupOption> options) {
        return new RadioGroup(RadioGroupComponentData.builder()
                .id(componentId)
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    /**
     * Creates a radio group.
     *
     * @param componentId The component id
     * @param customId A developer-defined identifier for the radio group.
     * @param options  The options that can be selected in the radio group.
     * @return A radio group with the given data.
     */
    public static RadioGroup of(int componentId, String customId, RadioGroupOption... options) {
        return new RadioGroup(RadioGroupComponentData.builder()
                .id(componentId)
                .customId(customId)
                .options(ComponentUtil.unwrap(options))
                .build());
    }

    public static RadioGroup of(RadioGroupComponentData data) {
        return new RadioGroup(data);
    }

    private RadioGroup(RadioGroupComponentData data) {
        super(data);
    }

    public List<RadioGroupOption> getOptions() {
        return this.getData()
                .options()
                .stream()
                .map(RadioGroupOption::of)
                .collect(Collectors.toList());
    }

    @Override
    public RadioGroup withComponentId(@Nullable Integer componentId) {
        return this.mutate(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    /**
     * Creates a new radio group with the same data as this one, but with required set to true
     *
     * @return A new required radio group with the same data as this one.
     */
    @Override
    public RadioGroup withRequired() {
        return this.mutate(builder -> builder.required(true));
    }

    /**
     * Creates a new radio group with the same data as this one, but depending on the value param it may be
     * required or not.
     *
     * @param required True if the radio group should be required otherwise False.
     * @return A new possibly required radio group with the same data as this one.
     */
    @Override
    public RadioGroup withRequired(boolean required) {
        return this.mutate(builder -> builder.required(required));
    }

    @Override
    public RadioGroup withCustomId(String customId) {
        return this.mutate(builder -> builder.customId(customId));
    }

    public RadioGroup withOptions(List<RadioGroupOption> options) {
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public RadioGroup withOptions(RadioGroupOption... options) {
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public RadioGroup withAddedOptions(List<RadioGroupOption> optionsToAdd) {
        List<RadioGroupOption> options = new ArrayList<>(this.getOptions());
        options.addAll(optionsToAdd);
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public RadioGroup withAddedOptions(RadioGroupOption... optionsToAdd) {
        List<RadioGroupOption> options = new ArrayList<>(this.getOptions());
        options.addAll(Arrays.asList(optionsToAdd));
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public RadioGroup withRemovedOptions(List<RadioGroupOption> optionsToRemove) {
        List<RadioGroupOption> options = new ArrayList<>(this.getOptions());
        options.removeAll(optionsToRemove);
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    public RadioGroup withRemovedOptions(RadioGroupOption... optionsToRemove) {
        List<RadioGroupOption> options = new ArrayList<>(this.getOptions());
        options.removeAll(Arrays.asList(optionsToRemove));
        return this.mutate(builder -> builder.options(ComponentUtil.unwrap(options)));
    }

    @Override
    public RadioGroup mutate(Consumer<RadioGroupComponentData.Builder> builderConsumer) {
        RadioGroupComponentData.Builder dataBuilder = RadioGroupComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new RadioGroup(dataBuilder.build());
    }
}
