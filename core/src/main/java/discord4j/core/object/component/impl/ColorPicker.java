package discord4j.core.object.component.impl;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.ICanBeRequired;
import discord4j.core.object.component.attribute.IHasComponentId;
import discord4j.core.object.component.attribute.IHasCustomId;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.discordjson.json.component.ColorPickerComponentData;
import discord4j.discordjson.possible.Possible;
import discord4j.rest.util.Color;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Represent a color picker component
 *
 * @see <a href="https://docs.discord.com/developers/components/reference#color-picker">ColorPicker</a>
 */
public class ColorPicker extends Component<ColorPickerComponentData>
        implements IMutable<ColorPicker, ColorPickerComponentData.Builder>,
        IHasCustomId<ColorPicker, ColorPickerComponentData.Builder>,
        ICanBeRequired<ColorPicker, ColorPickerComponentData.Builder>,
        IHasComponentId<ColorPicker, ColorPickerComponentData.Builder> {

    public static ColorPicker of(ColorPickerComponentData data) {
        return new ColorPicker(data);
    }

    /**
     * Create a new color picker component with the specified custom id
     *
     * @param customId The custom if of the new component
     * @return A new ColorPicker
     */
    public static ColorPicker of(String customId) {
        return new ColorPicker(ColorPickerComponentData.builder()
                .customId(customId)
                .build());
    }

    /**
     * Create a new color picker component with the specified custom id and default color
     *
     * @param customId The custom if of the new component
     * @param defaultColor The default color of the new component
     * @return A new ColorPicker
     */
    public static ColorPicker of(String customId, Color defaultColor) {
        return new ColorPicker(ColorPickerComponentData.builder()
                .customId(customId)
                .defaultValue(defaultColor.getRGB())
                .build());
    }

    /**
     * Create a new color picker component with the specified custom id
     *
     * @param componentId The component if of the new component
     * @param customId The custom if of the new component
     * @return A new ColorPicker
     */
    public static ColorPicker of(int componentId, String customId) {
        return new ColorPicker(ColorPickerComponentData.builder()
                .id(componentId)
                .customId(customId)
                .build());
    }

    /**
     * Create a new color picker component with the specified custom id and default color
     *
     * @param componentId The component if of the new component
     * @param customId The custom if of the new component
     * @param defaultColor The default color of the new component
     * @return A new ColorPicker
     */
    public static ColorPicker of(int componentId, String customId, Color defaultColor) {
        return new ColorPicker(ColorPickerComponentData.builder()
                .id(componentId)
                .customId(customId)
                .defaultValue(defaultColor.getRGB())
                .build());
    }

    protected ColorPicker(ColorPickerComponentData data) {
        super(data);
    }

    /**
     * Get the default color, if present
     *
     * @return A {@link Optional} containing the default color, if present
     */
    public Optional<Color> getDefaultColor() {
        return this.getData()
                .defaultValue()
                .toOptional()
                .map(Color::of);
    }

    /**
     * Get the selected color, if present
     *
     * @return A {@link Optional} containing the selected color, if present
     */
    public Optional<Color> getValue() {
        return Possible.flatOpt(this.getData().value())
                .map(Color::of);
    }

    /**
     * Create a copy of this component with a new default color
     *
     * @param color The new default color
     * @return A copy of this component
     */
    public ColorPicker withDefaultColor(@Nullable Color color) {
        return this.mutate(builder -> builder.defaultValue(Possible.ofNullable(color).map(Color::getRGB)));
    }

    @Override
    public ColorPicker mutate(Consumer<ColorPickerComponentData.Builder> builderConsumer) {
        ColorPickerComponentData.Builder dataBuilder = ColorPickerComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new ColorPicker(dataBuilder.build());
    }
}
