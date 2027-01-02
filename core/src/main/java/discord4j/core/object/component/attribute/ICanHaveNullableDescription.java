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

import discord4j.discordjson.json.component.attribute.ICanHaveNullableDescriptionData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface ICanHaveNullableDescription<C, B extends ICanHaveNullableDescriptionData.Builder>
        extends IMutable<C, B> {

    ICanHaveNullableDescriptionData getData();

    /**
     * Get the description, if present
     *
     * @return A {@link Optional} containing the description, if present
     */
    default Optional<String> getDescription() {
        return Possible.flatOpt(this.getData().description());
    }

    /**
     * Return a copy of this object with the description field set
     *
     * @param description the value to set for description
     * @return A copy of this object
     */
    default C withDescription(@Nullable String description) {
        return this.mutate(b -> b.description(Possible.of(Optional.ofNullable(description))));
    }
}
