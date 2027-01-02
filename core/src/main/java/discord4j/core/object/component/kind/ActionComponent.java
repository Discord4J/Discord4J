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
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Discord4J.  If not, see <http://www.gnu.org/licenses/>.
 */
package discord4j.core.object.component.kind;

import discord4j.discordjson.json.component.attribute.ICanHaveCustomIdData;
import discord4j.discordjson.json.component.attribute.IHasCustomIdData;

/**
 * A message component who can trigger an action.
 */
public interface ActionComponent {

    Object getData();

    default String getCustomId() {
        Object data = this.getData();
        if (data instanceof ICanHaveCustomIdData) {
            return ((ICanHaveCustomIdData) data).customId()
                    .toOptional()
                    .orElseThrow(() -> new IllegalStateException("Custom id not present for a component requiring " +
                            "one"));
        } else if (data instanceof IHasCustomIdData) {
            return ((IHasCustomIdData) data).customId();
        }

        throw new IllegalStateException("Custom id not present for a component requiring one");
    }

}
