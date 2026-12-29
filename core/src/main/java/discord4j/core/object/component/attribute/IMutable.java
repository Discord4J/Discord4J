package discord4j.core.object.component.attribute;

import java.util.function.Consumer;

public interface IMutable<C, B> {

    /**
     * Mutate the current object
     *
     * @param builderMutator The actions to mutate the object
     * @return A copy of the current object after applying the mutator
     */
    C mutate(Consumer<B> builderMutator);

}
