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
package discord4j.core.object.component.impl.selectmenu;

import discord4j.core.object.component.attribute.ICanBeDisabled;
import discord4j.core.object.component.attribute.ICanBeRequired;
import discord4j.core.object.component.attribute.ICanHavePlaceholder;
import discord4j.core.object.component.attribute.ICanHaveRangedValueCount;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IHasCustomId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.option.StringSelectOption;
import discord4j.discordjson.json.component.StringSelectComponentData;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Represent a string select menu component.
 *
 * @see <a href="https://docs.discord.com/developers/components/reference#string-select">Discord documentation</a>
 */
public class StringSelectMenu extends BaseSelectMenu<StringSelectComponentData>
        implements IMutable<StringSelectMenu, StringSelectComponentData.Builder>,
        IHasCustomId<StringSelectMenu, StringSelectComponentData.Builder>,
        ICanBeDisabled<StringSelectMenu, StringSelectComponentData.Builder>,
        ICanHaveRangedValueCount<StringSelectMenu, StringSelectComponentData.Builder>,
        ICanBeRequired<StringSelectMenu, StringSelectComponentData.Builder>,
        ICanHavePlaceholder<StringSelectMenu, StringSelectComponentData.Builder>,
        IHasComponentId<StringSelectMenu, StringSelectComponentData.Builder> {

    /**
     * Construct a new {@link StringSelectMenu} with the provided custom id
     *
     * @param customId The custom id of the new {@link StringSelectMenu}
     * @return A new {@link StringSelectMenu} with the provided custom id
     */
    public static StringSelectMenu of(String customId) {
        return new StringSelectMenu(StringSelectComponentData.builder()
                .customId(customId)
                .build());
    }

    /**
     * Construct a new {@link StringSelectMenu} with the provided component and custom ids
     *
     * @param componentId The component id of the new {@link StringSelectMenu}
     * @param customId    The custom id of the new {@link StringSelectMenu}
     * @return A new {@link StringSelectMenu} with the provided component and custom ids
     */
    public static StringSelectMenu of(int componentId, String customId) {
        return new StringSelectMenu(StringSelectComponentData.builder()
                .id(componentId)
                .customId(customId)
                .build());
    }

    /**
     * Construct a new {@link StringSelectMenu} with the provided component data
     *
     * @param data The component data
     * @return A new {@link StringSelectMenu} with the provided component data
     */
    public static StringSelectMenu of(StringSelectComponentData data) {
        return new StringSelectMenu(data);
    }

    protected StringSelectMenu(StringSelectComponentData data) {
        super(data);
    }

    /**
     * Return the options for this {@link StringSelectMenu}
     *
     * @return The {@link List} of {@link StringSelectOption} for this {@link StringSelectMenu}
     */
    public List<StringSelectOption> getOptions() {
        return this.getData()
                .options()
                .stream()
                .map(StringSelectOption::of)
                .collect(Collectors.toList());
    }

    /**
     * Create a new {@link StringSelectMenu} with the added {@link StringSelectOption}
     *
     * @param option The {@link StringSelectOption} to add
     * @return A new {@link StringSelectMenu} with the added {@link StringSelectOption}
     */
    public StringSelectMenu addOption(StringSelectOption option) {
        return this.mutate(builder -> builder.addOption(option.getData()));
    }

    /**
     * Create a new {@link StringSelectMenu} with the added {@link StringSelectOption}
     *
     * @param options The {@link StringSelectOption} to add
     * @return A new {@link StringSelectMenu} with the added {@link StringSelectOption}
     */
    public StringSelectMenu addOptions(StringSelectOption... options) {
        return this.mutate(builder -> builder.addAllOptions(Arrays.stream(options).map(StringSelectOption::getData).collect(Collectors.toList())));
    }

    /**
     * Create a new {@link StringSelectMenu} with the added {@link StringSelectOption}
     *
     * @param options The {@link StringSelectOption} to add
     * @return A new {@link StringSelectMenu} with the added {@link StringSelectOption}
     */
    public StringSelectMenu addOptions(List<StringSelectOption> options) {
        return this.mutate(builder -> builder.addAllOptions(options.stream().map(StringSelectOption::getData).collect(Collectors.toList())));
    }

    /**
     * Create a new {@link StringSelectMenu} with the provided {@link StringSelectOption}
     *
     * @param options The {@link StringSelectOption} to set
     * @return A new {@link StringSelectMenu} with the set {@link StringSelectOption}
     */
    public StringSelectMenu withOptions(StringSelectOption... options) {
        return this.mutate(builder -> builder.options(Arrays.stream(options).map(StringSelectOption::getData).collect(Collectors.toList())));
    }

    /**
     * Create a new {@link StringSelectMenu} with the provided {@link StringSelectOption}
     *
     * @param options The {@link StringSelectOption} to set
     * @return A new {@link StringSelectMenu} with the set {@link StringSelectOption}
     */
    public StringSelectMenu withOptions(List<StringSelectOption> options) {
        return this.mutate(builder -> builder.options(options.stream().map(StringSelectOption::getData).collect(Collectors.toList())));
    }

    @Override
    public StringSelectMenu mutate(Consumer<StringSelectComponentData.Builder> builderConsumer) {
        StringSelectComponentData.Builder dataBuilder = StringSelectComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new StringSelectMenu(dataBuilder.build());
    }
}
