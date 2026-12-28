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
package discord4j.core.object.component.impl.button;

import discord4j.core.object.component.impl.Button;
import discord4j.core.object.component.impl.data.ButtonStyle;
import discord4j.discordjson.json.component.ButtonComponentData;
import org.jspecify.annotations.Nullable;

/**
 * Represents a button with an unknown style
 */
public class UnknownButton extends Button {

    public static UnknownButton of(ButtonComponentData data) {
        return new UnknownButton(data);
    }

    protected UnknownButton(ButtonComponentData data) {
        super(data);
    }

    @Override
    public UnknownButton withComponentId(@Nullable Integer componentId) {
        throw new UnsupportedOperationException();
    }

    @Override
    public UnknownButton withDisabled() {
        throw new UnsupportedOperationException();
    }

    @Override
    public UnknownButton withDisabled(boolean disabled) {
        throw new UnsupportedOperationException();
    }

    @Override
    public UnknownButton withStyle(ButtonStyle style) {
        throw new UnsupportedOperationException();
    }
}
