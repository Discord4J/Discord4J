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

import discord4j.common.util.Snowflake;
import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.ICanBeRequired;
import discord4j.core.object.component.attribute.ICanHaveRangedValueCount;
import discord4j.core.object.component.attribute.IHasCustomId;
import discord4j.core.object.component.usage.ICanBeUsedInLabelComponent;
import discord4j.discordjson.json.component.FileUploadComponentData;
import discord4j.discordjson.json.component.ImmutableFileUploadComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * A File Upload component for modals.
 *
 * @see <a href="https://discord.com/developers/docs/components/reference#file-upload">File Upload</a>
 */
public class FileUpload
        extends Component<FileUploadComponentData>
        implements ICanBeUsedInLabelComponent, IHasCustomId, ICanHaveRangedValueCount, ICanBeRequired {

    /**
     * Creates a {@link FileUpload}.
     *
     * @param customId A developer-defined identifier
     * @return A {@link FileUpload}
     */
    public static FileUpload of(String customId) {
        return new FileUpload(FileUploadComponentData.builder().customId(customId).build());
    }

    /**
     * Creates a {@link FileUpload}.
     *
     * @param customId A developer-defined identifier
     * @param id the component id
     * @return A {@link FileUpload}
     */
    public static FileUpload of(String customId, int id) {
        return new FileUpload(FileUploadComponentData.builder().id(id).customId(customId).build());
    }

    public static FileUpload of(FileUploadComponentData data) {
        return new FileUpload(data);
    }

    private FileUpload(FileUploadComponentData data) {
        super(data);
    }

    /**
     * Get this file upload's custom id.
     *
     * @return A developer-defined custom id
     */
    public String getCustomId() {
        return this.getData().customId();
    }

    /**
     * Gets the file upload values, if any. Can be present with an empty list if no elements were added.
     *
     * @return the file upload's values
     */
    public Optional<List<Snowflake>> getValues() {
        return this.getData().values().toOptional().map(strings -> strings.stream().map(Snowflake::of).collect(Collectors.toList()));
    }

    /**
     * Retrieves the list of allowed file types for the file upload component.
     *
     * @return A list of allowed file types. Returns an empty list if no file types are defined.
     */
    public List<String> getFileTypes() {
        return this.getData().fileTypes().toOptional().orElse(Collections.emptyList());
    }

    /**
     * Creates a new file upload with the same data as this one, but with the given minimum values.
     *
     * @param minValues The new minimum values (0-10)
     * @return A new file upload with the given minimum values.
     */
    @Override
    public FileUpload withMinValues(int minValues) {
        return this.create(builder -> builder.minValues(minValues));
    }

    /**
     * Creates a new file upload with the same data as this one, but with the given maximum values.
     *
     * @param maxValues The new maximum values (1-10)
     * @return A new file upload with the given maximum values.
     */
    @Override
    public FileUpload withMaxValues(int maxValues) {
        return this.create(builder -> builder.maxValues(maxValues));
    }

    /**
     * Creates a new file upload with the same data as this one, but with the given allowed file types.
     *
     * @param fileTypes The new allowed file types. (ex: image, .pdf)
     * @return A new file upload with the given allowed file types.
     */
    public FileUpload withFileTypes(final List<String> fileTypes) {
        return this.create(builder -> builder.fileTypes(fileTypes));
    }

    @Override
    public FileUpload withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    @Override
    public FileUpload withRequired() {
        return this.create(builder -> builder.required(true));
    }

    @Override
    public FileUpload withRequired(boolean required) {
        return this.create(builder -> builder.required(required));
    }

    @Override
    public FileUpload withCustomId(String customId) {
        return this.create(builder -> builder.customId(customId));
    }

    private FileUpload create(Consumer<ImmutableFileUploadComponentData.Builder> builderConsumer) {
        ImmutableFileUploadComponentData.Builder dataBuilder = FileUploadComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new FileUpload(dataBuilder.build());
    }
}
