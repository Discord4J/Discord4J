package discord4j.core.event.dispatch;

import discord4j.core.event.domain.monetization.EntitlementCreateEvent;
import discord4j.core.event.domain.monetization.EntitlementDeleteEvent;
import discord4j.core.event.domain.monetization.EntitlementUpdateEvent;
import discord4j.core.object.monetization.Entitlement;
import discord4j.discordjson.json.EntitlementData;
import discord4j.discordjson.json.gateway.EntitlementCreate;
import discord4j.discordjson.json.gateway.EntitlementDelete;
import discord4j.discordjson.json.gateway.EntitlementUpdate;
import reactor.core.publisher.Mono;

public class MonetizationDispatchHandlers {

    static Mono<EntitlementCreateEvent> entitlementCreate(final DispatchContext<EntitlementCreate, Void> context) {
        final EntitlementData entitlementData = context.getDispatch().entitlement();

        return Mono.just(new EntitlementCreateEvent(context.getGateway(), context.getShardInfo(), new Entitlement(context.getGateway(), entitlementData)));
    }

    static Mono<EntitlementUpdateEvent> entitlementUpdate(final DispatchContext<EntitlementUpdate, Void> context) {
        final EntitlementData entitlementData = context.getDispatch().entitlement();

        return Mono.just(new EntitlementUpdateEvent(context.getGateway(), context.getShardInfo(), new Entitlement(context.getGateway(), entitlementData)));
    }

    static Mono<EntitlementDeleteEvent> entitlementDelete(final DispatchContext<EntitlementDelete, Void> context) {
        final EntitlementData entitlementData = context.getDispatch().entitlement();

        return Mono.just(new EntitlementDeleteEvent(context.getGateway(), context.getShardInfo(), new Entitlement(context.getGateway(), entitlementData)));
    }

}
