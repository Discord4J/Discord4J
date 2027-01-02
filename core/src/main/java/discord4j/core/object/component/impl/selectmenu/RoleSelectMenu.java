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

import discord4j.common.util.Snowflake;
import discord4j.core.object.component.attribute.ICanBeDisabled;
import discord4j.core.object.component.attribute.ICanBeRequired;
import discord4j.core.object.component.attribute.ICanHavePlaceholder;
import discord4j.core.object.component.attribute.ICanHaveRangedValueCount;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IHasCustomId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.discordjson.Id;
import discord4j.discordjson.json.SelectDefaultValueData;
import discord4j.discordjson.json.component.RoleSelectComponentData;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Represent a role select menu component.
 *
 * @see <a href="https://docs.discord.com/developers/components/reference#role-select">Discord documentation</a>
 */
public class RoleSelectMenu extends BaseSelectMenu<RoleSelectComponentData>
        implements IMutable<RoleSelectMenu, RoleSelectComponentData.Builder>,
        IHasCustomId<RoleSelectMenu, RoleSelectComponentData.Builder>,
        ICanBeDisabled<RoleSelectMenu, RoleSelectComponentData.Builder>,
        ICanHaveRangedValueCount<RoleSelectMenu, RoleSelectComponentData.Builder>,
        ICanBeRequired<RoleSelectMenu, RoleSelectComponentData.Builder>,
        ICanHavePlaceholder<RoleSelectMenu, RoleSelectComponentData.Builder>,
        IHasComponentId<RoleSelectMenu, RoleSelectComponentData.Builder> {

    public static final String DEFAULT_VALUE_DATA_TYPE = "role";

    /**
     * Construct a new {@link RoleSelectMenu} with the provided custom id
     *
     * @param customId The custom id of the new {@link RoleSelectMenu}
     * @return A new {@link RoleSelectMenu} with the provided custom id
     */
    public static RoleSelectMenu of(String customId) {
        return new RoleSelectMenu(RoleSelectComponentData.builder()
                .customId(customId)
                .build());
    }

    /**
     * Construct a new {@link RoleSelectMenu} with the provided component and custom ids
     *
     * @param componentId The component id of the new {@link RoleSelectMenu}
     * @param customId    The custom id of the new {@link RoleSelectMenu}
     * @return A new {@link RoleSelectMenu} with the provided component and custom ids
     */
    public static RoleSelectMenu of(int componentId, String customId) {
        return new RoleSelectMenu(RoleSelectComponentData.builder()
                .id(componentId)
                .customId(customId)
                .build());
    }

    /**
     * Construct a new {@link RoleSelectMenu} with the provided component data
     *
     * @param data The component data
     * @return A new {@link RoleSelectMenu} with the provided component data
     */
    public static RoleSelectMenu of(RoleSelectComponentData data) {
        return new RoleSelectMenu(data);
    }

    protected RoleSelectMenu(RoleSelectComponentData data) {
        super(data);
    }

    /**
     * Create a new {@link RoleSelectMenu} with the added default value
     *
     * @param id The id of the role to add as a default value
     * @return A new {@link RoleSelectMenu} with the added default value
     */
    public RoleSelectMenu addDefaultValue(Snowflake id) {
        return this.mutate(builder -> builder.addDefaultValue(
                SelectDefaultValueData.builder()
                        .id(Id.of(id.asString()))
                        .type(RoleSelectMenu.DEFAULT_VALUE_DATA_TYPE)
                        .build())
        );
    }

    /**
     * Create a new {@link RoleSelectMenu} with the added default values
     *
     * @param ids The ids of the roles to add as default values
     * @return A new {@link RoleSelectMenu} with the added default values
     */
    public RoleSelectMenu addDefaultValues(Snowflake... ids) {
        return this.mutate(builder -> builder.addAllDefaultValues(
                Arrays.stream(ids)
                        .map(id -> {
                            return SelectDefaultValueData.builder()
                                    .id(Id.of(id.asString()))
                                    .type(RoleSelectMenu.DEFAULT_VALUE_DATA_TYPE)
                                    .build();

                        })
                        .collect(Collectors.toList()))
        );
    }

    /**
     * Create a new {@link RoleSelectMenu} with the added default values
     *
     * @param ids The ids of the roles to add as default values
     * @return A new {@link RoleSelectMenu} with the added default values
     */
    public RoleSelectMenu addDefaultValues(List<Snowflake> ids) {
        return this.mutate(builder -> builder.addAllDefaultValues(
                ids.stream()
                        .map(id -> {
                            return SelectDefaultValueData.builder()
                                    .id(Id.of(id.asString()))
                                    .type(RoleSelectMenu.DEFAULT_VALUE_DATA_TYPE)
                                    .build();

                        })
                        .collect(Collectors.toList()))
        );
    }

    /**
     * Create a new {@link RoleSelectMenu} with the provided default values
     *
     * @param ids The ids of the roles to set as default values
     * @return A new {@link RoleSelectMenu} with the provided default values
     */
    public RoleSelectMenu withDefaultValues(Snowflake... ids) {
        return this.mutate(builder -> builder.defaultValues(
                Arrays.stream(ids)
                        .map(id -> {
                            return SelectDefaultValueData.builder()
                                    .id(Id.of(id.asString()))
                                    .type(RoleSelectMenu.DEFAULT_VALUE_DATA_TYPE)
                                    .build();

                        })
                        .collect(Collectors.toList()))
        );
    }

    /**
     * Create a new {@link RoleSelectMenu} with the provided default values
     *
     * @param ids The ids of the roles to set as default values
     * @return A new {@link RoleSelectMenu} with the provided default values
     */
    public RoleSelectMenu withDefaultValues(List<Snowflake> ids) {
        return this.mutate(builder -> builder.defaultValues(
                ids.stream()
                        .map(id -> {
                            return SelectDefaultValueData.builder()
                                    .id(Id.of(id.asString()))
                                    .type(RoleSelectMenu.DEFAULT_VALUE_DATA_TYPE)
                                    .build();

                        })
                        .collect(Collectors.toList()))
        );
    }

    /**
     * Return the default values for this {@link RoleSelectMenu}
     *
     * @return The {@link List} of default values for this {@link RoleSelectMenu}
     */
    public List<Snowflake> getDefaultValues() {
        return this.getData()
                .defaultValues()
                .toOptional()
                .orElse(Collections.emptyList())
                .stream()
                .map(SelectDefaultValueData::id)
                .map(Snowflake::of)
                .collect(Collectors.toList());
    }

    @Override
    public RoleSelectMenu mutate(Consumer<RoleSelectComponentData.Builder> builderConsumer) {
        RoleSelectComponentData.Builder dataBuilder = RoleSelectComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new RoleSelectMenu(dataBuilder.build());
    }
}
