package discord4j.core.object.component.attribute;

import java.util.function.Consumer;

public interface IMutable<C, B> {

    C mutate(Consumer<B> builderMutator);

}
