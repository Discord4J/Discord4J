package discord4j.core.object.component.impl;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.attribute.ICanBeRequiredComponent;
import discord4j.core.object.component.attribute.IHasCustomIdComponent;
import discord4j.discordjson.json.component.ColorPickerComponentData;
import discord4j.discordjson.json.component.ImmutableColorPickerComponentData;
import discord4j.discordjson.possible.Possible;
import discord4j.rest.util.Color;
import org.jspecify.annotations.Nullable;

import java.util.Optional;
import java.util.function.Consumer;

public class ColorPicker extends Component<ColorPickerComponentData>
        implements IHasCustomIdComponent, ICanBeRequiredComponent {

    public static ColorPicker of(ColorPickerComponentData data) {
        return new ColorPicker(data);
    }

    public static ColorPicker of(String customId) {
        return new ColorPicker(ColorPickerComponentData.builder()
                .customId(customId)
                .build());
    }

    public static ColorPicker of(String customId, Color defaultColor) {
        return new ColorPicker(ColorPickerComponentData.builder()
                .customId(customId)
                .defaultValue(defaultColor.getRGB())
                .build());
    }

    public static ColorPicker of(int componentId, String customId) {
        return new ColorPicker(ColorPickerComponentData.builder()
                .id(componentId)
                .customId(customId)
                .build());
    }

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

    public Optional<Color> getDefaultColor() {
        return this.getData()
                .defaultValue()
                .toOptional()
                .map(Color::of);
    }

    public Optional<Color> getValue() {
        return Possible.flatOpt(this.getData().value())
                .map(Color::of);
    }

    @Override
    public ColorPicker withComponentId(@Nullable Integer componentId) {
        return this.create(builder -> builder.id(Possible.ofNullable(componentId)));
    }

    @Override
    public ColorPicker withCustomId(String customId) {
        return this.create(builder -> builder.customId(customId));
    }

    @Override
    public ColorPicker withRequired() {
        return this.create(builder -> builder.required(true));
    }

    @Override
    public ColorPicker withRequired(boolean required) {
        return this.create(builder -> builder.required(required));
    }

    public ColorPicker withDefaultColor(@Nullable Color color) {
        return this.create(builder -> builder.defaultValue(Possible.ofNullable(color).map(Color::getRGB)));
    }

    private ColorPicker create(Consumer<ImmutableColorPickerComponentData.Builder> builderConsumer) {
        ImmutableColorPickerComponentData.Builder dataBuilder =
                ColorPickerComponentData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new ColorPicker(dataBuilder.build());
    }
}
