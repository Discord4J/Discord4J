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

import discord4j.discordjson.json.component.attribute.ICanBeExpandedData;
import discord4j.discordjson.possible.Possible;

public interface ICanBeExpanded<C, B extends ICanBeExpandedData.Builder> extends IMutable<C, B> {

    ICanBeExpandedData getData();

    /**
     * Gets whether the component is expanded
     *
     * @return Whether the component is expanded.
     */
    default boolean isExpanded() {
        return this.getData().expanded().toOptional().orElse(false);
    }

    default C withExpanded() {
        return this.mutate(b -> b.expanded(Possible.of(true)));
    }

    default C withExpanded(boolean expanded) {
        return this.mutate(b -> b.expanded(Possible.of(expanded)));
    }
}
