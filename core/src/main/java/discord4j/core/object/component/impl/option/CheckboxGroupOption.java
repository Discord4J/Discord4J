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
package discord4j.core.object.component.impl.option;

import discord4j.core.object.component.attribute.ICanBeDefault;
import discord4j.core.object.component.attribute.ICanHaveDescription;
import discord4j.core.object.component.attribute.IHasLabel;
import discord4j.core.object.component.attribute.IHasValue;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.kind.DataHolder;
import discord4j.discordjson.json.component.CheckboxGroupComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;


/**
 * An option displayed in a checkbox group.
 */
public class CheckboxGroupOption implements DataHolder<CheckboxGroupComponentData.CheckboxGroupOptionData>,
        IMutable<CheckboxGroupOption, CheckboxGroupComponentData.CheckboxGroupOptionData.Builder>,
        IHasValue, IHasLabel, ICanHaveDescription, ICanBeDefault {

    /**
     * Creates a checkbox group option.
     *
     * @param label The user-facing name of the option
     * @param value A developer-defined identifier for the option.
     * @return A checkbox group option with the given data.
     */
    public static CheckboxGroupOption of(String label, String value) {
        return CheckboxGroupOption.of(label, value, false);
    }

    /**
     * Creates a selected-by-default checkbox group option.
     * <p>
     * Default options are selected by default.
     *
     * @param label The user-facing name of the option
     * @param value A developer-defined identifier for the option.
     * @return A selected-by-default checkbox group option with the given data.
     */
    public static CheckboxGroupOption ofDefault(String label, String value) {
        return CheckboxGroupOption.of(label, value, true);
    }

    public static CheckboxGroupOption of(String label, String value, boolean isSelectedByDefault) {
        return new CheckboxGroupOption(CheckboxGroupComponentData.CheckboxGroupOptionData.builder()
                .label(label)
                .value(value)
                .isDefault(isSelectedByDefault)
                .build());
    }

    public static CheckboxGroupOption of(CheckboxGroupComponentData.CheckboxGroupOptionData data) {
        return new CheckboxGroupOption(data);
    }

    private final CheckboxGroupComponentData.CheckboxGroupOptionData data;

    protected CheckboxGroupOption(CheckboxGroupComponentData.CheckboxGroupOptionData data) {
        this.data = data;
    }

    @Override
    public CheckboxGroupComponentData.CheckboxGroupOptionData getData() {
        return this.data;
    }

    /**
     * Creates a new possibly-selected-by-default option with the same data as this one.
     *
     * @param isDefault Whether the option should be selected by default.
     * @return A new option with the given default state.
     */
    @Override
    public CheckboxGroupOption withIsDefault(@Nullable Boolean isDefault) {
        return this.create(builder -> builder.isDefault(Possible.ofNullable(isDefault)));
    }

    @Override
    public CheckboxGroupOption withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    @Override
    public CheckboxGroupOption withValue(String value) {
        return this.create(builder -> builder.value(value));
    }

    /**
     * Creates a new option with the same data as this one, but with the given description.
     *
     * @param description The additional description of the option.
     * @return A new option with the given description.
     */
    public CheckboxGroupOption withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.ofNullable(description)));
    }

    @Override
    public CheckboxGroupOption mutate(Consumer<CheckboxGroupComponentData.CheckboxGroupOptionData.Builder> builderConsumer) {
        CheckboxGroupComponentData.CheckboxGroupOptionData.Builder dataBuilder =
                CheckboxGroupComponentData.CheckboxGroupOptionData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new CheckboxGroupOption(dataBuilder.build());
    }
}
