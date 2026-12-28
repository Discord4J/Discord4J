package discord4j.core.object.component.impl.option;

import discord4j.core.object.component.attribute.ICanBeDefault;
import discord4j.core.object.component.attribute.ICanHaveDescription;
import discord4j.core.object.component.attribute.IHasLabel;
import discord4j.core.object.component.attribute.IHasValue;
import discord4j.core.object.component.attribute.IMutable;
import discord4j.core.object.component.kind.DataHolder;
import discord4j.discordjson.json.component.ImmutableRadioGroupOptionData;
import discord4j.discordjson.json.component.RadioGroupComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.function.Consumer;

/**
 * An option displayed in a radio group.
 */
public class RadioGroupOption implements DataHolder<RadioGroupComponentData.RadioGroupOptionData>,
        IMutable<RadioGroupOption, RadioGroupComponentData.RadioGroupOptionData.Builder>,
        IHasValue, IHasLabel, ICanHaveDescription, ICanBeDefault {

    /**
     * Creates a radio group option.
     *
     * @param label The user-facing name of the option
     * @param value A developer-defined identifier for the option.
     * @return A radio group option with the given data.
     */
    public static RadioGroupOption of(String label, String value) {
        return of(label, value, null, false);
    }

    /**
     * Creates a default radio group option.
     * <p>
     * Default options are selected by default.
     *
     * @param label The user-facing name of the option
     * @param value A developer-defined identifier for the option.
     * @return A default radio group option with the given data.
     */
    public static RadioGroupOption ofDefault(String label, String value) {
        return of(label, value, null, true);
    }

    /**
     * Creates a radio group option.
     *
     * @param label       The user-facing name of the option
     * @param value       A developer-defined identifier for the option.
     * @param description An optional description for the option
     * @return A radio group option with the given data.
     */
    public static RadioGroupOption of(String label, String value, @Nullable String description) {
        return of(label, value, description, false);
    }

    /**
     * Creates a default radio group option.
     * <p>
     * Default options are selected by default.
     *
     * @param label       The user-facing name of the option
     * @param value       A developer-defined identifier for the option.
     * @param description An optional description for the option
     * @return A default radio group option with the given data.
     */
    public static RadioGroupOption ofDefault(String label, String value, @Nullable String description) {
        return of(label, value, description, true);
    }

    public static RadioGroupOption of(RadioGroupComponentData.RadioGroupOptionData data) {
        return new RadioGroupOption(data);
    }

    private static RadioGroupOption of(String label, String value, @Nullable String description,
                                       boolean isSelectedByDefault) {
        return new RadioGroupOption(RadioGroupComponentData.RadioGroupOptionData.builder()
                .label(label)
                .value(value)
                .description(Possible.ofNullable(description))
                .isDefault(isSelectedByDefault)
                .build());
    }

    private final RadioGroupComponentData.RadioGroupOptionData data;

    RadioGroupOption(RadioGroupComponentData.RadioGroupOptionData data) {
        this.data = data;
    }

    @Override
    public RadioGroupComponentData.RadioGroupOptionData getData() {
        return this.data;
    }

    /**
     * Creates a new option with the same data as this one, but with the given label.
     *
     * @param label The new label for the option.
     * @return A new option with the given label.
     */
    @Override
    public RadioGroupOption withLabel(String label) {
        return this.create(builder -> builder.label(label));
    }

    /**
     * Creates a new option with the same data as this one, but with the given value.
     *
     * @param value The new value for the option.
     * @return A new option with the given value.
     */
    @Override
    public RadioGroupOption withValue(String value) {
        return this.create(builder -> builder.value(value));
    }

    /**
     * Creates a new option with the same data as this one, but with the given description.
     *
     * @param description The additional description of the option.
     * @return A new option with the given description.
     */
    @Override
    public RadioGroupOption withDescription(@Nullable String description) {
        return this.create(builder -> builder.description(Possible.ofNullable(description)));
    }

    /**
     * Creates a new possibly selected-by-default option with the same data as this one.
     *
     * @param isDefault Whether the option should be selected by default.
     * @return A new option with the given selected-by-default state.
     */
    public RadioGroupOption withIsDefault(@Nullable Boolean isDefault) {
        return this.create(builder -> builder.isDefault(isDefault));
    }

    @Override
    public RadioGroupOption mutate(Consumer<RadioGroupComponentData.RadioGroupOptionData.Builder> builderConsumer) {
        RadioGroupComponentData.RadioGroupOptionData.Builder dataBuilder =
                RadioGroupComponentData.RadioGroupOptionData.builder().from(this.getData());
        builderConsumer.accept(dataBuilder);
        return new RadioGroupOption(dataBuilder.build());
    }

}
