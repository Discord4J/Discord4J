package discord4j.core.object.component.impl.option;

import discord4j.core.object.component.impl.RadioGroup;
import discord4j.discordjson.json.component.RadioGroupComponentData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

import java.util.Optional;

/**
 * An option displayed in a radio group.
 */
public class RadioGroupOption {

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
    public static RadioGroupOption ofSelectedByDefault(String label, String value) {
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
    public static RadioGroupOption ofSelectedByDefault(String label, String value, @Nullable String description) {
        return of(label, value, description, true);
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

    public RadioGroupComponentData.RadioGroupOptionData getData() {
        return data;
    }

    /**
     * Gets the option's label.
     *
     * @return The option's label.
     */
    public String getLabel() {
        return data.label();
    }

    /**
     * Gets the option's value.
     *
     * @return The option's value.
     */
    public String getValue() {
        return data.value();
    }

    /**
     * Gets the option's description.
     *
     * @return The option's description.
     */
    public Optional<String> getDescription() {
        return data.description().toOptional();
    }

    /**
     * Gets whether the option is selected by default.
     *
     * @return Whether the option is selected by default.
     */
    public boolean isSelectedByDefault() {
        return data.isDefault().toOptional().orElse(false);
    }

    /**
     * Creates a new option with the same data as this one, but with the given label.
     *
     * @param label The new label for the option.
     * @return A new option with the given label.
     */
    public RadioGroupOption withLabel(String label) {
        return new RadioGroupOption(RadioGroupComponentData.RadioGroupOptionData.builder().from(data).label(label).build());
    }

    /**
     * Creates a new option with the same data as this one, but with the given value.
     *
     * @param value The new value for the option.
     * @return A new option with the given value.
     */
    public RadioGroupOption withValue(String value) {
        return new RadioGroupOption(RadioGroupComponentData.RadioGroupOptionData.builder().from(data).value(value).build());
    }

    /**
     * Creates a new option with the same data as this one, but with the given description.
     *
     * @param description The additional description of the option.
     * @return A new option with the given description.
     */
    public RadioGroupOption withDescription(String description) {
        return new RadioGroupOption(RadioGroupComponentData.RadioGroupOptionData.builder().from(data).description(description).build());
    }

    /**
     * Creates a new possibly selected-by-default option with the same data as this one.
     *
     * @param isSelectedByDefault Whether the option should be selected by default.
     * @return A new option with the given selected-by-default state.
     */
    public RadioGroupOption withSelectedByDefault(boolean isSelectedByDefault) {
        return new RadioGroupOption(RadioGroupComponentData.RadioGroupOptionData.builder().from(data).isDefault(isSelectedByDefault).build());
    }

}
