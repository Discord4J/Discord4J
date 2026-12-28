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
import discord4j.core.object.component.attribute.ICanBeDefault;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.usage.ICanBeUsedInLabelComponent;
import discord4j.discordjson.json.component.CheckboxComponentData;
import discord4j.discordjson.json.component.CheckboxGroupComponentData;
import discord4j.discordjson.json.component.ImmutableCheckboxComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

public class Checkbox extends Component<CheckboxComponentData>
        implements IMutable<Checkbox, CheckboxComponentData.Builder>, ICanBeUsedInLabelComponent, ICanBeDefault {

    /**
     * Creates a checkbox.
     *
     * @param customId A developer-defined identifier for the checkbox.
     * @return A checkbox with the given data.
     */
    public static Checkbox of(String customId) {
        ImmutableCheckboxComponentData.Builder builder = CheckboxComponentData.builder()
                .customId(customId);

        return new Checkbox(builder.build());
    }

    /**
     * Creates a checkbox.
     *
     * @param customId A developer-defined identifier for the checkbox.
     * @return A checkbox with the given data.
     */
    public static Checkbox of(int id, String customId) {
        ImmutableCheckboxComponentData.Builder builder = CheckboxComponentData.builder()
                .id(id)
                .customId(customId);

        return new Checkbox(builder.build());
    }

    /**
     * Creates a checkbox.
     *
     * @param customId A developer-defined identifier for the checkbox.
     * @param value    The initial value of the checkbox.
     * @return A checkbox with the given data.
     */
    public static Checkbox of(String customId, boolean value) {
        ImmutableCheckboxComponentData.Builder builder = CheckboxComponentData.builder()
                .customId(customId)
                .isDefault(value);

        return new Checkbox(builder.build());
    }

    /**
     * Creates a checkbox.
     *
     * @param customId A developer-defined identifier for the checkbox.
     * @param value    The initial value of the checkbox.
     * @return A checkbox with the given data.
     */
    public static Checkbox of(int id, String customId, boolean value) {
        ImmutableCheckboxComponentData.Builder builder = CheckboxComponentData.builder()
                .id(id)
                .customId(customId)
                .isDefault(value);

        return new Checkbox(builder.build());
    }

    public static Checkbox of(CheckboxComponentData data) {
        return new Checkbox(data);
    }

    private Checkbox(CheckboxComponentData data) {
        super(data);
    }

    /**
     * Gets the checkbox's value. Defaults to false if not present.
     *
     * @return the checkbox's value
     */
    public boolean getValue() {
        return getData()
                .value()
                .toOptional()
                .map(Boolean::parseBoolean)
                .orElse(false);
    }

    @Override
    public Checkbox withComponentId(@Nullable Integer componentId) {
        return new Checkbox(CheckboxComponentData.builder().from(this.getData()).id(Possible.ofNullable(componentId)).build());
    }

    @Override
    public Checkbox withIsDefault(@Nullable Boolean isDefault) {
        return new Checkbox(CheckboxComponentData.builder().from(this.getData()).isDefault(Possible.ofNullable(isDefault)).build());
    }

    @Override
    public Checkbox mutate(Consumer<CheckboxComponentData.Builder> builderConsumer) {
        CheckboxComponentData.Builder dataBuilder = CheckboxComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new Checkbox(dataBuilder.build());
    }
}
