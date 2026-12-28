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
import discord4j.core.object.component.impl.item.MediaGalleryItem;
import discord4j.core.object.component.kind.TopLevelMessageComponent;
import discord4j.core.object.component.usage.ICanBeUsedInCollapsibleComponent;
import discord4j.core.object.component.usage.ICanBeUsedInContainerComponent;
import discord4j.core.object.component.util.ComponentUtil;
import discord4j.discordjson.json.component.ImmutableMediaGalleryComponentData;
import discord4j.discordjson.json.component.MediaGalleryComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * A media gallery component for message.
 *
 * @apiNote This component require {@link discord4j.core.object.entity.Message.Flag#IS_COMPONENTS_V2}
 * @see <a href="https://discord.com/developers/docs/components/reference#media-gallery">Media Gallery</a>
 */
public class MediaGallery extends Component<MediaGalleryComponentData>
        implements TopLevelMessageComponent, ICanBeUsedInContainerComponent, ICanBeUsedInCollapsibleComponent {

    /**
     * Creates an {@link MediaGallery} with the given {@link MediaGalleryItem}.
     *
     * @param mediaGalleryItems The items for the gallery
     * @return A {@link MediaGallery} containing the given items
     */
    public static MediaGallery of(MediaGalleryItem... mediaGalleryItems) {
        return MediaGallery.of(Arrays.asList(mediaGalleryItems));
    }

    /**
     * Creates an {@link MediaGallery} with the given {@link MediaGalleryItem}.
     *
     * @param mediaGalleryItems The items for the gallery
     * @return A {@link MediaGallery} containing the given items
     */
    public static MediaGallery of(List<MediaGalleryItem> mediaGalleryItems) {
        return new MediaGallery(MediaGalleryComponentData.builder()
                .addAllItems(mediaGalleryItems.stream().map(MediaGalleryItem::getData).collect(Collectors.toList()))
                .build());
    }

    /**
     * Creates an {@link MediaGallery} with the given {@link MediaGalleryItem}.
     *
     * @param id                the component id
     * @param mediaGalleryItems The items for the gallery
     * @return A {@link MediaGallery} containing the given items
     */
    public static MediaGallery of(int id, MediaGalleryItem... mediaGalleryItems) {
        return MediaGallery.of(id, Arrays.asList(mediaGalleryItems));
    }

    /**
     * Creates an {@link MediaGallery} with the given {@link MediaGalleryItem}.
     *
     * @param id                the component id
     * @param mediaGalleryItems The items for the gallery
     * @return A {@link MediaGallery} containing the given items
     */
    public static MediaGallery of(int id, List<MediaGalleryItem> mediaGalleryItems) {
        return new MediaGallery(MediaGalleryComponentData.builder()
                .id(id)
                .addAllItems(mediaGalleryItems.stream().map(MediaGalleryItem::getData).collect(Collectors.toList()))
                .build());
    }

    protected MediaGallery(Integer id, List<MediaGalleryItem> mediaGalleryItems) {
        this(MediaGalleryComponentData.builder()
                .id(Possible.ofNullable(id))
                .addAllItems(mediaGalleryItems.stream().map(MediaGalleryItem::getData).collect(Collectors.toList()))
                .build());
    }

    public static MediaGallery of(MediaGalleryComponentData data) {
        return new MediaGallery(data);
    }

    private MediaGallery(MediaGalleryComponentData data) {
        super(data);
    }

    /**
     * Gets the media items.
     *
     * @return A list of {@link MediaGalleryItem}
     */
    public List<MediaGalleryItem> getItems() {
        return this.getData()
                .items()
                .stream()
                .map(MediaGalleryItem::of)
                .collect(Collectors.toList());
    }

    @Override
    public MediaGallery withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    public MediaGallery withItems(List<MediaGalleryItem> items) {
        return this.create(builder -> builder.items(ComponentUtil.unwrap(items)));
    }

    public MediaGallery withItems(MediaGalleryItem... items) {
        return this.create(builder -> builder.items(ComponentUtil.unwrap(items)));
    }

    public MediaGallery withAddedItems(List<MediaGalleryItem> itemsToAdd) {
        List<MediaGalleryItem> items = new ArrayList<>(this.getItems());
        items.addAll(itemsToAdd);
        return this.create(builder -> builder.items(ComponentUtil.unwrap(items)));
    }

    public MediaGallery withAddedItems(MediaGalleryItem... itemsToAdd) {
        List<MediaGalleryItem> items = new ArrayList<>(this.getItems());
        items.addAll(Arrays.asList(itemsToAdd));
        return this.create(builder -> builder.items(ComponentUtil.unwrap(items)));
    }

    public MediaGallery withRemovedItems(List<MediaGalleryItem> itemsToRemove) {
        List<MediaGalleryItem> items = new ArrayList<>(this.getItems());
        items.removeAll(itemsToRemove);
        return this.create(builder -> builder.items(ComponentUtil.unwrap(items)));
    }

    public MediaGallery withRemovedItems(MediaGalleryItem... itemsToRemove) {
        List<MediaGalleryItem> items = new ArrayList<>(this.getItems());
        items.removeAll(Arrays.asList(itemsToRemove));
        return this.create(builder -> builder.items(ComponentUtil.unwrap(items)));
    }

    private MediaGallery create(Consumer<ImmutableMediaGalleryComponentData.Builder> builderConsumer) {
        ImmutableMediaGalleryComponentData.Builder dataBuilder =
                MediaGalleryComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new MediaGallery(dataBuilder.build());
    }
}
