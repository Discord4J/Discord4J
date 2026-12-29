package discord4j.core.object.component.attribute;

import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

public interface ICanBeDefault<C, B extends ICanBeDefaultData.Builder> extends IMutable<C, B> {

    ICanBeDefaultData getData();

    /**
     * Return if this object is the default value
     *
     * @return if this object is the default value
     */
    default boolean isDefault() {
        return this.getData().isDefault().toOptional().orElse(false);
    }

    /**
     * Return a copy of this object with the default field set
     *
     * @param isDefault the value to set for default
     * @return A copy of this object
     */
    default C withIsDefault(@Nullable Boolean isDefault) {
        return this.mutate(b -> b.isDefault(Possible.ofNullable(isDefault)));
    }
}
