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
package discord4j.core.object.component.impl;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.ICanBeSpoiler;
import discord4j.core.object.component.attribute.ICanHaveDescription;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IHasMedia;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.data.ThumbnailSize;
import discord4j.core.object.component.impl.item.UnfurledMediaItem;
import discord4j.core.object.component.usage.ICanBeUsedAsAccessoryComponent;
import discord4j.discordjson.json.component.ThumbnailComponentData;
import discord4j.discordjson.possible.Possible;

import java.util.function.Consumer;

/**
 * A thumbnail component for message.
 *
 * @apiNote This component require {@link discord4j.core.object.entity.Message.Flag#IS_COMPONENTS_V2}
 * @see <a href="https://discord.com/developers/docs/components/reference#thumbnail">Thumbnail</a>
 */
public class Thumbnail
        extends Component<ThumbnailComponentData>
        implements ICanBeUsedAsAccessoryComponent,
        IMutable<Thumbnail, ThumbnailComponentData.Builder>,
        ICanHaveDescription<Thumbnail, ThumbnailComponentData.Builder>,
        ICanBeSpoiler<Thumbnail, ThumbnailComponentData.Builder>,
        IHasMedia<Thumbnail, ThumbnailComponentData.Builder>,
        IHasComponentId<Thumbnail, ThumbnailComponentData.Builder> {

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param media The media for this thumbnail
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(UnfurledMediaItem media) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .media(media.getData())
                .build());
    }

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param media       The media for this thumbnail
     * @param description The description for this thumbnail
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(UnfurledMediaItem media, String description) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .media(media.getData())
                .description(Possible.ofNullable(description))
                .build());
    }

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param media   The media for this thumbnail
     * @param spoiler If this component is a spoiler
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(UnfurledMediaItem media, boolean spoiler) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .media(media.getData())
                .spoiler(spoiler)
                .build());
    }

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param media       The media for this thumbnail
     * @param description The description for this thumbnail
     * @param spoiler     If this component is a spoiler
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(UnfurledMediaItem media, String description, boolean spoiler) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .media(media.getData())
                .description(Possible.ofNullable(description))
                .spoiler(spoiler)
                .build());
    }

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param id    the component id
     * @param media The media for this thumbnail
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(int id, UnfurledMediaItem media) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .id(id)
                .media(media.getData())
                .build());
    }

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param id          the component id
     * @param media       The media for this thumbnail
     * @param description The description for this thumbnail
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(int id, UnfurledMediaItem media, String description) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .id(id)
                .media(media.getData())
                .description(Possible.ofNullable(description))
                .build());
    }

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param id      the component id
     * @param media   The media for this thumbnail
     * @param spoiler If this component is a spoiler
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(int id, UnfurledMediaItem media, boolean spoiler) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .id(id)
                .media(media.getData())
                .spoiler(spoiler)
                .build());
    }

    /**
     * Creates a {@link Thumbnail}.
     *
     * @param id          the component id
     * @param media       The media for this thumbnail
     * @param description The description for this thumbnail
     * @param spoiler     If this component is a spoiler
     * @return A {@link Thumbnail}
     */
    public static Thumbnail of(int id, UnfurledMediaItem media, String description, boolean spoiler) {
        return new Thumbnail(ThumbnailComponentData.builder()
                .id(id)
                .media(media.getData())
                .description(Possible.ofNullable(description))
                .spoiler(spoiler)
                .build());
    }

    protected Thumbnail(Integer id, UnfurledMediaItem media, String description, boolean spoiler) {
        this(ThumbnailComponentData.builder()
                .id(Possible.ofNullable(id))
                .media(media.getData())
                .description(Possible.ofNullable(description))
                .spoiler(spoiler)
                .build());
    }

    public static Thumbnail of(ThumbnailComponentData data) {
        return new Thumbnail(data);
    }

    private Thumbnail(ThumbnailComponentData data) {
        super(data);
    }

    /**
     * Get the size of this thumbnail. Defaults to {@code LARGE_RESPONSIVE} if not provided.
     *
     * @return The size of this thumbnail
     */
    public ThumbnailSize getSize() {
        return ThumbnailSize.of(this.getData().size().toOptional().orElse(0));
    }

    /**
     * Construct a new thumbnail from this one with a given new size
     *
     * @param size The size of the new thumbnail
     * @return A copy of this thumbnail
     */
    public Thumbnail withSize(ThumbnailSize size) {
        return this.mutate(b -> b.size(size.getValue()));
    }

    @Override
    public Thumbnail mutate(Consumer<ThumbnailComponentData.Builder> builderConsumer) {
        ThumbnailComponentData.Builder dataBuilder = ThumbnailComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new Thumbnail(dataBuilder.build());
    }
}
