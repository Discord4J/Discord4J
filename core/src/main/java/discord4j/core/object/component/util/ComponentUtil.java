package discord4j.core.object.component.util;

import discord4j.core.object.component.kind.BaseComponent;
import discord4j.core.object.component.kind.DataHolder;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class ComponentUtil {

    public static <H extends DataHolder<D>, D> List<D> unwrap(List<H> list) {
        return list.stream().map(DataHolder::getData).collect(Collectors.toList());
    }

    @SafeVarargs
    public static <H extends DataHolder<D>, D> List<D> unwrap(H... list) {
        return Arrays.stream(list).map(DataHolder::getData).collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    public static <H extends BaseComponent, D> List<D> unwrapC(List<H> list) {
        return list.stream()
                .map(h -> (D) h.getData())
                .collect(Collectors.toList());
    }

    @SuppressWarnings("unchecked")
    public static <H extends BaseComponent, D> List<D> unwrapC(H... list) {
        return Arrays.stream(list)
                .map(h -> (D) h.getData())
                .collect(Collectors.toList());
    }

    private ComponentUtil() {
    }

}
