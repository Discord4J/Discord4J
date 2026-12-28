package discord4j.core.object.component.attribute;

import discord4j.discordjson.json.component.attribute.interaction.IHasValuesInInteractionsData;

import java.util.Collections;
import java.util.List;

public interface IHasValuesInInteractions {

    IHasValuesInInteractionsData getData();

    default List<String> getValues() {
        return this.getData()
                .values()
                .toOptional()
                .orElse(Collections.emptyList());
    }

}
