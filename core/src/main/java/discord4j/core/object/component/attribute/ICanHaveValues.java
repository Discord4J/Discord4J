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

import discord4j.discordjson.json.component.attribute.ICanHaveValuesData;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.List;

public interface ICanHaveValues {

    ICanHaveValuesData getData();

    default List<String> getValues() {
        return this.getData().values().toOptional().orElse(Collections.emptyList());
    }

    Object withValues(@Nullable List<String> values);

    Object withValues(@Nullable String... values);

}
