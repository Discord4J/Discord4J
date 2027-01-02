package discord4j.core.object.component.attribute;

import discord4j.core.object.component.Component;
import discord4j.core.object.component.kind.BaseComponent;
import discord4j.discordjson.json.component.attribute.IHasChildsComponentData;

import java.util.List;
import java.util.stream.Collectors;

public interface IHasChildsComponent {

    IHasChildsComponentData getData();

    /**
     * Get the child components of this object
     *
     * @return A {@link List} containing the direct child components of this object
     */
    default List<BaseComponent> getComponents() {
        return this.getData()
                .components()
                .stream()
                .map(Component::fromData)
                .collect(Collectors.toList());
    }

    // Note: due to possible usage restrictions like ICanBeUsedInActionRowComponent, there are no withXXX methods

}
