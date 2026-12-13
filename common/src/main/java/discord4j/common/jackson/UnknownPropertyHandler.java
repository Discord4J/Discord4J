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
package discord4j.common.jackson;

import tools.jackson.core.JsonParser;
import tools.jackson.databind.DeserializationContext;
import tools.jackson.databind.ValueDeserializer;
import tools.jackson.databind.deser.DeserializationProblemHandler;

public class UnknownPropertyHandler extends DeserializationProblemHandler {

    private final boolean ignoreUnknown;

    public UnknownPropertyHandler(boolean ignoreUnknown) {
        this.ignoreUnknown = ignoreUnknown;
    }

    @Override
    public boolean handleUnknownProperty(DeserializationContext ctx, JsonParser parser, ValueDeserializer<?> deser,
                                         Object beanOrClass, String propertyName) {
        if (!ignoreUnknown) {
            return false;
        }
        parser.skipChildren();
        return true;
    }
}
