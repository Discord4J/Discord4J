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

package discord4j.common;

import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.PropertyAccessor;
import discord4j.common.jackson.UnknownPropertyHandler;
import discord4j.discordjson.possible.PossibleFilter;
import discord4j.discordjson.possible.PossibleModule;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

import java.util.function.Function;

/**
 * Provides a centralized Jackson 3 {@link ObjectMapper} allowing customization and
 * reuse across the application.
 * <p>
 * Jackson 3 mappers are immutable, so customizations are expressed as functions over a
 * {@link JsonMapper.Builder} and applied while the mapper is built.
 */
public class JacksonResources {

    /**
     * A function over {@link JsonMapper.Builder} applying all the required options for Discord4J operations.
     */
    public static final Function<JsonMapper.Builder, JsonMapper.Builder> INITIALIZER = builder -> builder
            .addModule(new PossibleModule())
            .changeDefaultVisibility(visibility -> visibility
                    .withVisibility(PropertyAccessor.ALL, JsonAutoDetect.Visibility.NONE)
                    .withVisibility(PropertyAccessor.GETTER, JsonAutoDetect.Visibility.PUBLIC_ONLY)
                    .withVisibility(PropertyAccessor.CREATOR, JsonAutoDetect.Visibility.ANY)
                    .withScalarConstructorVisibility(JsonAutoDetect.Visibility.ANY))
            .changeDefaultPropertyInclusion(inclusion -> JsonInclude.Value.construct(JsonInclude.Include.CUSTOM,
                    JsonInclude.Include.ALWAYS, PossibleFilter.class, null));

    /**
     * A function over {@link JsonMapper.Builder} to handle unknown properties without throwing errors.
     */
    public static final Function<JsonMapper.Builder, JsonMapper.Builder> HANDLE_UNKNOWN_PROPERTIES =
            builder -> builder.addHandler(new UnknownPropertyHandler(true));

    private final ObjectMapper objectMapper;

    private JacksonResources(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    /**
     * Create with a pre-configured {@link ObjectMapper} for all Discord4J related operations.
     */
    public static JacksonResources create() {
        return new JacksonResources(INITIALIZER.andThen(HANDLE_UNKNOWN_PROPERTIES).apply(JsonMapper.builder()).build());
    }

    /**
     * Create based on the given {@link JsonMapper} applying on it all changes required for Discord4J related
     * operations.
     */
    public static JacksonResources createFromObjectMapper(JsonMapper objectMapper) {
        return new JacksonResources(INITIALIZER.andThen(HANDLE_UNKNOWN_PROPERTIES).apply(objectMapper.rebuild()).build());
    }

    /**
     * Return a new {@link JacksonResources} based on the current mapper but applying the given function to a
     * builder derived from it.
     *
     * @param transformer a function to customize the builder of the current mapper
     * @return a new instance with the {@code transformer} applied
     */
    public JacksonResources withMapperFunction(Function<JsonMapper.Builder, JsonMapper.Builder> transformer) {
        JsonMapper.Builder builder = ((JsonMapper) objectMapper).rebuild();
        return new JacksonResources(transformer.apply(builder).build());
    }

    /**
     * Get the {@link ObjectMapper} configured by this provider.
     *
     * @return a Jackson ObjectMapper used to map POJOs to and from JSON format
     */
    public ObjectMapper getObjectMapper() {
        return objectMapper;
    }
}
