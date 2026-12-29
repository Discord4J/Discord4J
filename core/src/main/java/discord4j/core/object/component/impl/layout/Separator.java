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
package discord4j.core.object.component.impl.layout;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.impl.data.SpacingSize;
import discord4j.core.object.component.kind.TopLevelMessageComponent;
import discord4j.core.object.component.usage.ICanBeUsedInCollapsibleComponent;
import discord4j.core.object.component.usage.ICanBeUsedInContainerComponent;
import discord4j.discordjson.json.component.SeparatorComponentData;
import discord4j.discordjson.possible.Possible;

import java.util.function.Consumer;

/**
 * A separator component for message.
 *
 * @apiNote This component require {@link discord4j.core.object.entity.Message.Flag#IS_COMPONENTS_V2}
 * @see <a href="https://discord.com/developers/docs/components/reference#separator">Separator</a>
 */
public class Separator extends Component<SeparatorComponentData> implements TopLevelMessageComponent,
        ICanBeUsedInContainerComponent, ICanBeUsedInCollapsibleComponent,
        IMutable<Separator, SeparatorComponentData.Builder>,
        IHasComponentId<Separator, SeparatorComponentData.Builder> {

    /**
     * Creates a {@link Separator}.
     *
     * @return A {@link Separator}
     */
    public static Separator of() {
        return new Separator(SeparatorComponentData.builder().build());
    }

    /**
     * Creates a {@link Separator}.
     *
     * @param visible If the separator is visible
     * @return A {@link Separator}
     */
    public static Separator of(boolean visible) {
        return new Separator(SeparatorComponentData.builder()
                .divider(visible)
                .build());
    }

    /**
     * Creates a {@link Separator}.
     *
     * @param spacingSize The spacing size for the separator
     * @return A {@link Separator}
     */
    public static Separator of(SpacingSize spacingSize) {
        return new Separator(SeparatorComponentData.builder()
                .spacing(spacingSize.getValue())
                .build());
    }

    /**
     * Creates a {@link Separator}.
     *
     * @param visible     If the separator is visible
     * @param spacingSize The spacing size for the separator
     * @return A {@link Separator}
     */
    public static Separator of(boolean visible, SpacingSize spacingSize) {
        return new Separator(SeparatorComponentData.builder()
                .divider(visible)
                .spacing(spacingSize.getValue())
                .build());
    }

    /**
     * Creates a {@link Separator}.
     *
     * @param id the component id
     * @return A {@link Separator}
     */
    public static Separator of(int id) {
        return new Separator(SeparatorComponentData.builder()
                .id(id)
                .build());
    }

    /**
     * Creates a {@link Separator}.
     *
     * @param id      the component id
     * @param visible If the separator is visible
     * @return A {@link Separator}
     */
    public static Separator of(int id, boolean visible) {
        return new Separator(SeparatorComponentData.builder()
                .id(id)
                .divider(visible)
                .build());
    }

    /**
     * Creates a {@link Separator}.
     *
     * @param id          the component id
     * @param spacingSize The spacing size for the separator
     * @return A {@link Separator}
     */
    public static Separator of(int id, SpacingSize spacingSize) {
        return new Separator(SeparatorComponentData.builder()
                .id(id)
                .spacing(spacingSize.getValue())
                .build());
    }

    /**
     * Creates a {@link Separator}.
     *
     * @param id          the component id
     * @param visible     If the separator is visible
     * @param spacingSize The spacing size for the separator
     * @return A {@link Separator}
     */
    public static Separator of(int id, boolean visible, SpacingSize spacingSize) {
        return new Separator(SeparatorComponentData.builder()
                .id(id)
                .divider(visible)
                .spacing(spacingSize.getValue())
                .build());
    }

    protected Separator(Integer id, boolean visible, SpacingSize spacingSize) {
        this(SeparatorComponentData.builder()
                .id(Possible.ofNullable(id))
                .divider(visible)
                .spacing(spacingSize.getValue())
                .build());
    }

    public static Separator of(SeparatorComponentData data) {
        return new Separator(data);
    }

    private Separator(SeparatorComponentData data) {
        super(data);
    }

    /**
     * Gets if this separator is a divider.
     *
     * @return {@code true} if is a divider, false otherwise
     */
    public boolean isDivider() {
        return this.getData().divider().toOptional().orElse(true);
    }

    public Separator withIsDivider(boolean isDivider) {
        return this.mutate(builder -> builder.divider(isDivider));
    }

    /**
     * Gets if the separator is visible
     *
     * @return {@code true} if visible, false otherwise
     */
    public boolean isVisible() {
        return this.isDivider();
    }

    /**
     * Gets the spacing size for this separator.
     *
     * @return An {@code SpacingSize}
     */
    public SpacingSize getSpacingSize() {
        return SpacingSize.of(this.getData().spacing().toOptional().orElse(1));
    }

    public Separator withSpacingSize(SpacingSize spacingSize) {
        return this.mutate(builder -> builder.spacing(spacingSize.getValue()));
    }

    @Override
    public Separator mutate(Consumer<SeparatorComponentData.Builder> builderConsumer) {
        SeparatorComponentData.Builder dataBuilder = SeparatorComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new Separator(dataBuilder.build());
    }
}
