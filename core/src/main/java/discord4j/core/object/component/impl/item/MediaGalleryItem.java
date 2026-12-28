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
package discord4j.core.object.component.impl.item;

import discord4j.core.object.component.attribute.ICanBeSpoiler;
import discord4j.core.object.component.attribute.ICanHaveNullableDescription;
import discord4j.core.object.component.attribute.IHasMedia;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.kind.DataHolder;
import discord4j.discordjson.json.ImmutableMediaGalleryItemData;
import discord4j.discordjson.json.MediaGalleryItemData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Represents a Media Gallery item.
 */
public class MediaGalleryItem implements DataHolder<MediaGalleryItemData>,
        IMutable<MediaGalleryItem, ImmutableMediaGalleryItemData.Builder>,
        IHasMedia, ICanHaveNullableDescription, ICanBeSpoiler {

    /**
     * Creates an {@code MediaGalleryItem}.
     *
     * @param mediaItem The {@link UnfurledMediaItem} item for display
     * @return An {@code MediaGalleryItem} containing the given items
     */
    public static MediaGalleryItem of(UnfurledMediaItem mediaItem) {
        return new MediaGalleryItem(MediaGalleryItemData.builder().media(mediaItem.getData()).build());
    }

    /**
     * Creates an {@code MediaGalleryItem}.
     *
     * @param mediaItem   The {@link UnfurledMediaItem} item for display
     * @param description The description for this item
     * @return An {@code MediaGalleryItem} containing the given items
     */
    public static MediaGalleryItem of(UnfurledMediaItem mediaItem, String description) {
        return new MediaGalleryItem(MediaGalleryItemData.builder()
                .media(mediaItem.getData())
                .description(Possible.of(Optional.ofNullable(description)))
                .build());
    }

    /**
     * Creates an {@code MediaGalleryItem}.
     *
     * @param mediaItem The {@link UnfurledMediaItem} item for display
     * @param spoiler   If this component it's a spoiler
     * @return An {@code MediaGalleryItem} containing the given items
     */
    public static MediaGalleryItem of(UnfurledMediaItem mediaItem, boolean spoiler) {
        return new MediaGalleryItem(MediaGalleryItemData.builder()
                .media(mediaItem.getData())
                .spoiler(spoiler)
                .build());
    }

    /**
     * Creates an {@code MediaGalleryItem}.
     *
     * @param mediaItem   The {@link UnfurledMediaItem} item for display
     * @param description The description for this item
     * @param spoiler     If this component it's a spoiler
     * @return An {@code MediaGalleryItem} containing the given items
     */
    public static MediaGalleryItem of(UnfurledMediaItem mediaItem, String description, boolean spoiler) {
        return new MediaGalleryItem(MediaGalleryItemData.builder()
                .media(mediaItem.getData())
                .description(Possible.of(Optional.ofNullable(description)))
                .spoiler(spoiler)
                .build());
    }

    private final MediaGalleryItemData data;

    protected MediaGalleryItem(UnfurledMediaItem mediaItem, String description, boolean spoiler) {
        this(MediaGalleryItemData.builder()
                .media(mediaItem.getData())
                .description(Possible.of(Optional.ofNullable(description)))
                .spoiler(spoiler)
                .build());
    }

    public static MediaGalleryItem of(MediaGalleryItemData data) {
        return new MediaGalleryItem(data);
    }

    private MediaGalleryItem(MediaGalleryItemData data) {
        this.data = data;
    }

    @Override
    public MediaGalleryItemData getData() {
        return this.data;
    }

    @Override
    public MediaGalleryItem withMedia(UnfurledMediaItem media) {
        return this.create(builder -> builder.media(media.getData()));
    }

    @Override
    public MediaGalleryItem withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.of(Optional.ofNullable(description))));
    }

    @Override
    public MediaGalleryItem withSpoiler() {
        return this.create(builder -> builder.spoiler(true));
    }

    @Override
    public MediaGalleryItem withSpoiler(boolean spoiler) {
        return this.create(builder -> builder.spoiler(spoiler));
    }

    @Override
    public MediaGalleryItem mutate(Consumer<ImmutableMediaGalleryItemData.Builder> builderConsumer) {
        ImmutableMediaGalleryItemData.Builder dataBuilder = MediaGalleryItemData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new MediaGalleryItem(dataBuilder.build());
    }
}
