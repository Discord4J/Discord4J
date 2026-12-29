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

import discord4j.discordjson.json.component.attribute.IHasValueData;

public interface IHasValue<C, B extends IHasValueData.Builder> extends IMutable<C, B> {

    IHasValueData getData();

    /**
     * Get the value
     *
     * @return The value
     */
    default String getValue() {
        return this.getData().value();
    }

    /**
     * Return a copy of this object with the value field set
     *
     * @param value the value to set for value
     * @return A copy of this object
     */
    default C withValue(String value) {
        return this.mutate(b -> b.value(value));
    }
}
