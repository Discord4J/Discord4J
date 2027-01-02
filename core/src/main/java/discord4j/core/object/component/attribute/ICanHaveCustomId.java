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

import discord4j.discordjson.json.component.attribute.ICanHaveCustomIdData;
import discord4j.discordjson.possible.Possible;

public interface ICanHaveCustomId<C, B extends ICanHaveCustomIdData.Builder> extends IMutable<C, B> {

    ICanHaveCustomIdData getData();

    /**
     * Return a copy of this object with the customId field set
     *
     * @param customId the value to set for customId
     * @return A copy of this object
     */
    default C withCustomId(String customId) {
        return this.mutate(b -> b.customId(Possible.of(customId)));
    }
}
