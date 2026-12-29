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

import discord4j.discordjson.json.component.attribute.ICanBeDisabledData;
import discord4j.discordjson.possible.Possible;

public interface ICanBeDisabled<C, B extends ICanBeDisabledData.Builder> extends IMutable<C, B> {

    ICanBeDisabledData getData();

    /**
     * Gets whether the component is disabled
     *
     * @return Whether the component is disabled.
     */
    default boolean isDisabled() {
        return this.getData().disabled().toOptional().orElse(false);
    }

    /**
     * Return a copy of this object with the disabled field set to true
     *
     * @return A copy of this object
     */
    default C withDisabled() {
        return this.mutate(b -> b.disabled(Possible.of(true)));
    }

    /**
     * Return a copy of this object with the disabled field set
     *
     * @param disabled the value to set for disabled
     * @return A copy of this object
     */
    default C withDisabled(boolean disabled) {
        return this.mutate(b -> b.disabled(Possible.of(disabled)));
    }

}
