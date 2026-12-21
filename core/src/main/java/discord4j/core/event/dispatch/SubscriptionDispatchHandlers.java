/*
 * This file is part of Discord4J.
 *
 * Discord4J is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Discord4J is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE. See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Discord4J. If not, see <http://www.gnu.org/licenses/>.
 */
package discord4j.core.event.dispatch;

import discord4j.core.event.domain.monetization.SubscriptionCreateEvent;
import discord4j.core.event.domain.monetization.SubscriptionDeleteEvent;
import discord4j.core.event.domain.monetization.SubscriptionUpdateEvent;
import discord4j.core.object.monetization.Subscription;
import discord4j.discordjson.json.SubscriptionData;
import discord4j.discordjson.json.gateway.SubscriptionCreate;
import discord4j.discordjson.json.gateway.SubscriptionDelete;
import discord4j.discordjson.json.gateway.SubscriptionUpdate;
import reactor.core.publisher.Mono;

public class SubscriptionDispatchHandlers {

    static Mono<SubscriptionCreateEvent> subscriptionCreate(final DispatchContext<SubscriptionCreate, Void> context) {
        final SubscriptionData data = context.getDispatch().subscription();

        return Mono.just(new SubscriptionCreateEvent(context.getGateway(), context.getShardInfo(), new Subscription(context.getGateway(), data)));
    }

    static Mono<SubscriptionUpdateEvent> subscriptionUpdate(final DispatchContext<SubscriptionUpdate, Void> context) {
        final SubscriptionData data = context.getDispatch().subscription();

        return Mono.just(new SubscriptionUpdateEvent(context.getGateway(), context.getShardInfo(), new Subscription(context.getGateway(), data)));
    }

    static Mono<SubscriptionDeleteEvent> subscriptionDelete(final DispatchContext<SubscriptionDelete, Void> context) {
        final SubscriptionData data = context.getDispatch().subscription();

        return Mono.just(new SubscriptionDeleteEvent(context.getGateway(), context.getShardInfo(), new Subscription(context.getGateway(), data)));
    }

}
