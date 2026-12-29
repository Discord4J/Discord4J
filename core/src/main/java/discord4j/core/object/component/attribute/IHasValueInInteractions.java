package discord4j.core.object.component.attribute;

import discord4j.discordjson.json.component.attribute.interaction.IHasValueInInteractionsData;

import java.util.Optional;

public interface IHasValueInInteractions {

    IHasValueInInteractionsData getData();

    /**
     * Get the value, if present
     *
     * @return A {@link Optional} containing the value, if present
     */
    default Optional<String> getValue() {
        return this.getData()
                .value()
                .toOptional();
    }

}
