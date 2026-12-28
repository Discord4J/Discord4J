package discord4j.core.object.component.attribute;

import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import org.jspecify.annotations.Nullable;

public interface ICanBeDefault {

    ICanBeDefaultData getData();

    default boolean isDefault() {
        return this.getData().isDefault().toOptional().orElse(false);
    }

    Object withIsDefault(@Nullable Boolean isDefault);

}
