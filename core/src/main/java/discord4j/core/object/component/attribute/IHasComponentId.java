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

import discord4j.discordjson.json.component.attribute.ICanHaveIdData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

public interface IHasComponentId<C, B extends ICanHaveIdData.Builder> extends IMutable<C, B> {

    ICanHaveIdData getData();

    /**
     * Get the component id
     *
     * @return The component id, may be null if not set currently
     */
    default @Nullable Integer getComponentId() {
        return this.getData().id().toOptional().orElse(null);
    }

    /**
     * Return a copy of this object with the component id field set
     *
     * @param id the value to set for component id
     * @return A copy of this object
     */
    default C withComponentId(Integer id) {
        return this.mutate(b -> b.id(Possible.ofNullable(id)));
    }
}
