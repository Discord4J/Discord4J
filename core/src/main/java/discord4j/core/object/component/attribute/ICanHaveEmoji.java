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

import discord4j.core.object.emoji.Emoji;
import discord4j.discordjson.json.component.attribute.ICanHaveEmojiData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

public interface ICanHaveEmoji<C, B extends ICanHaveEmojiData.Builder> extends IMutable<C, B> {

    ICanHaveEmojiData getData();

    /**
     * Get the emoji, if present
     *
     * @return A {@link Optional} containing the emoji, if present
     */
    default Optional<Emoji> getEmoji() {
        return this.getData()
                .emoji()
                .toOptional()
                .map(Emoji::of);
    }

    /**
     * Return a copy of this object with the emoji field set
     *
     * @param emoji the value to set for emoji
     * @return A copy of this object
     */
    default C withEmoji(@Nullable Emoji emoji) {
        return this.mutate(b -> b.emoji(Possible.ofNullable(emoji).map(Emoji::asEmojiData)));
    }
}
