package discord4j.core.object.component.attribute;

import discord4j.discordjson.json.component.attribute.ICanBeDefaultData;
import discord4j.discordjson.possible.Possible;
import org.jspecify.annotations.Nullable;

public interface ICanBeDefault<C, B extends ICanBeDefaultData.Builder> extends IMutable<C, B> {

    ICanBeDefaultData getData();

    default boolean isDefault() {
        return this.getData().isDefault().toOptional().orElse(false);
    }

    default C withIsDefault(@Nullable Boolean isDefault) {
        return this.mutate(b -> b.isDefault(Possible.ofNullable(isDefault)));
    }
}
