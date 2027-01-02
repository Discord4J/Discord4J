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
package discord4j.core.object.component.attribute;

import discord4j.discordjson.json.component.attribute.ICanHaveValueData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface ICanHaveValue<C, B extends ICanHaveValueData.Builder> extends IMutable<C, B> {

    ICanHaveValueData getData();

    /**
     * Get the value, if present
     *
     * @return A {@link Optional} containing the value, if present
     */
    default Optional<String> getValue() {
        return this.getData().value().toOptional();
    }

    /**
     * Return a copy of this object with the value field set
     *
     * @param value the value to set for value
     * @return A copy of this object
     */
    default C withValue(@Nullable String value) {
        return this.mutate(b -> b.value(Possible.ofNullable(value)));
    }
}
