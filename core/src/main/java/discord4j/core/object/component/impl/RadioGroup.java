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
import discord4j.core.object.component.impl.option.RadioGroupOption;
import discord4j.core.object.component.kind.BaseComponent;
import discord4j.core.object.component.usage.ICanBeUsedInLabelComponent;
import discord4j.discordjson.json.component.ImmutableRadioGroupComponentData;
import discord4j.discordjson.json.component.RadioGroupComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class RadioGroup extends Component<RadioGroupComponentData> implements ICanBeUsedInLabelComponent {

    /**
     * Creates a radio group.
     *
     * @param customId A developer-defined identifier for the radio group.
     * @param options  The options that can be selected in the radio group.
     * @return A radio group with the given data.
     */
    public static RadioGroup of(String customId, List<RadioGroupOption> options) {
        Objects.requireNonNull(options);
        ImmutableRadioGroupComponentData.Builder builder = RadioGroupComponentData.builder()
                .customId(customId);

        builder.options(options.stream().map(RadioGroupOption::getData).collect(Collectors.toList()));

        return new RadioGroup(builder.build());
    }

    /**
     * Creates a radio group.
     *
     * @param customId A developer-defined identifier for the radio group.
     * @param options  The options that can be selected in the radio group.
     * @return A radio group with the given data.
     */
    public static RadioGroup of(int id, String customId, List<RadioGroupOption> options) {
        Objects.requireNonNull(options);
        ImmutableRadioGroupComponentData.Builder builder = RadioGroupComponentData.builder()
                .id(id)
                .customId(customId);

        builder.options(options.stream().map(RadioGroupOption::getData).collect(Collectors.toList()));

        return new RadioGroup(builder.build());
    }

    public static RadioGroup of(RadioGroupComponentData data) {
        return new RadioGroup(data);
    }

    private RadioGroup(RadioGroupComponentData data) {
        super(data);
    }

    /**
     * Gets the component value, if any. Can be present with an empty list if no value was selected.
     *
     * @return the component's value
     */
    public Optional<String> getValue() {
        return getData().value().toOptional();
    }

    /**
     * Creates a new radio group with the same data as this one, but depending on the value param it may be
     * required or not.
     *
     * @param value True if the radio group should be required otherwise False.
     * @return A new possibly required radio group with the same data as this one.
     */
    public RadioGroup required(boolean value) {
        return of(RadioGroupComponentData.builder().from(getData()).required(value).build());
    }

    @Override
    public RadioGroup withComponentId(@Nullable Integer componentId) {
        return new RadioGroup(RadioGroupComponentData.builder().from(this.getData()).id(Possible.ofNullable(componentId)).build());
    }
}
