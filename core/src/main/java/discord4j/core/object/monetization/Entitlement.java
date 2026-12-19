package discord4j.core.object.monetization;

import discord4j.common.annotations.Experimental;
import discord4j.common.util.Snowflake;
import discord4j.core.GatewayDiscordClient;
import discord4j.core.object.entity.Entity;
import discord4j.core.object.entity.Guild;
import discord4j.core.object.entity.User;
import discord4j.discordjson.json.EntitlementData;
import discord4j.discordjson.possible.Possible;
import reactor.core.publisher.Mono;

import java.time.Instant;
import java.util.Optional;

/**
 * Represents a Discord entitlement.
 *
 * @see <a href="https://discord.com/developers/docs/monetization/entitlements">Discord Documentation</a>
 */
@Experimental // These methods could not be tested due to the lack of a Discord verified application
public class Entitlement implements Entity {

    private final GatewayDiscordClient gateway;
    private final EntitlementData data;

    /**
     * Constructs an {@code Entitlement} with an associated {@link GatewayDiscordClient} and Discord data.
     *
     * @param gateway The {@link GatewayDiscordClient} associated to this object.
     * @param data The raw data as represented by Discord.
     */
    public Entitlement(final GatewayDiscordClient gateway, final EntitlementData data) {
        this.gateway = gateway;
        this.data = data;
    }

    @Override
    public GatewayDiscordClient getClient() {
        return this.gateway;
    }

    @Override
    public Snowflake getId() {
        return Snowflake.of(this.getData().id());
    }

    /**
     * Gets the data of the entitlement.
     *
     * @return The data of the entitlement.
     */
    public EntitlementData getData() {
        return this.data;
    }

    /**
     * Gets the SKU ID associated with this entitlement.
     *
     * @return The SKU ID associated with this entitlement.
     */
    public Snowflake getSkuId() {
        return Snowflake.of(this.getData().skuId());
    }

    /**
     * Gets the SKU associated with this entitlement.
     *
     * @return A {@link Mono} that completes with the SKU associated with this entitlement. If an error occurs, it will
     * be emitted through the {@link Mono}.
     */
    public Mono<SKU> getSku() {
        return this.getClient().getSKUs().filter(sku -> sku.getId().equals(getSkuId())).next();
    }

    /**
     * Gets the application ID associated with this entitlement.
     *
     * @return The application ID associated with this entitlement.
     */
    public Snowflake getApplicationId() {
        return Snowflake.of(this.getData().applicationId());
    }

    /**
     * Gets the user ID of the entitlement.
     * Only present if the entitlement corresponds to a user subscription.
     *
     * @return An {@link Optional} containing the user ID of the entitlement.
     */
    public Optional<Snowflake> getUserId() {
        return this.getData().userId().toOptional().map(Snowflake::of);
    }

    /**
     * Gets the user of the entitlement.
     *
     * @return A {@link Mono} that completes with the user of the entitlement. If an error occurs, it will be emitted
     * through the {@link Mono}. If the entitlement is not associated with a user, the {@link Mono} will complete empty.
     */
    public Mono<User> getUser() {
        return this.getUserId().map(this.getClient()::getUserById).orElse(Mono.empty());
    }

    /**
     * Gets the guild ID of the entitlement.
     * Only present if the entitlement corresponds to a guild subscription.
     *
     * @return An {@link Optional} containing the guild ID of the entitlement.
     */
    public Optional<Snowflake> getGuildId() {
        return this.getData().guildId().toOptional().map(Snowflake::of);
    }

    /**
     * Gets the guild of the entitlement.
     *
     * @return A {@link Mono} that completes with the guild of the entitlement. If an error occurs, it will be emitted
     * through the {@link Mono}. If the entitlement is not associated with a guild, the {@link Mono} will complete
     * empty.
     */
    public Mono<Guild> getGuild() {
        return this.getGuildId().map(this.getClient()::getGuildById).orElse(Mono.empty());
    }

    /**
     * Gets the owner ID of the entitlement. This is either the user ID or guild ID,
     * depending on the type of entitlement.
     *
     * @return An {@link Optional} containing the owner ID of the entitlement.
     */
    public Optional<Snowflake> getOwnerId() {
        final Optional<Snowflake> userId = this.getUserId();
        if (userId.isPresent()) {
            return userId;
        }
        return this.getGuildId();
    }

    /**
     * Gets the type of entitlement.
     *
     * @return The type of entitlement.
     */
    public Type getType() {
        return Type.of(this.getData().type());
    }

    /**
     * Gets whether the entitlement has been deleted. Entitlement deletions are infrequent, and occur when:
     * <ul>
     * <li>Discord issues a refund for a subscription</li>
     * <li>Discord removes an entitlement from a user via internal tooling</li>
     * </ul>
     * Entitlements are not deleted when they expire.
     *
     * @return Whether the entitlement has been deleted.
     */
    public boolean isDeleted() {
        return this.getData().deleted();
    }

    /**
     * Gets the start time of the entitlement.
     * Not present for test entitlements.
     *
     * @return An {@link Optional} containing the start time of the entitlement.
     */
    public Optional<Instant> getStartsAt() {
        return Possible.flatOpt(this.getData().startsAt()).map(Instant::parse);
    }

    /**
     * Gets the end time of the entitlement.
     * Not present for test entitlements.
     *
     * @return An {@link Optional} containing the end time of the entitlement.
     */
    public Optional<Instant> getEndsAt() {
        return Possible.flatOpt(this.getData().endsAt()).map(Instant::parse);
    }

    /**
     * Gets the subscription ID of the entitlement.
     * Not present for test entitlements.
     *
     * @return An {@link Optional} containing the subscription ID of the entitlement.
     */
    public Optional<Snowflake> getSubscriptionId() {
        return this.getData().subscriptionId().toOptional().map(Snowflake::of);
    }

    /**
     * Consumes the entitlement.
     * Only applicable to entitlements that are consumable ({@link SKU.Type#CONSUMABLE}). Consuming an entitlement
     * will mark it as consumed, and it will no longer be available for use.
     *
     * @return A {@link Mono} that completes when the entitlement has been consumed. If an error occurs, it will be
     * emitted through the {@link Mono}.
     */
    public Mono<Void> consume() {
        return this.getClient().getRestClient().getMonetizationService().consumeEntitlement(getApplicationId().asLong(),
            getId().asLong());
    }

    /**
     * Gets whether the entitlement has been consumed.
     *
     * @return Whether the entitlement has been consumed.
     */
    public boolean isConsumed() {
        return this.getData().consumed().toOptional().orElse(false);
    }

    public enum OwnerType {

        /* Unknown owner type */
        UNKNOWN(-1),

        /* Represents a guild */
        GUILD(1),

        /* Represents a user */
        USER(2);

        /**
         * The underlying value as represented by Discord.
         */
        private final int value;

        /**
         * Constructs an {@code OwnerType}.
         *
         * @param value The underlying value as represented by Discord.
         */
        OwnerType(final int value) {
            this.value = value;
        }

        /**
         * Gets the underlying value as represented by Discord.
         *
         * @return The underlying value as represented by Discord.
         */
        public int getValue() {
            return this.value;
        }

        /**
         * Gets the owner type. It is guaranteed that invoking {@link #getValue()} from the returned enum will equal
         * ({@code ==}) the supplied {@code value}.
         *
         * @param value The underlying value as represented by Discord.
         * @return The owner type.
         */
        public static OwnerType of(final int value) {
            switch (value) {
                case 1:
                    return GUILD;
                case 2:
                    return USER;
                default:
                    return UNKNOWN;
            }
        }

    }

    public enum Type {

        /* Unknown type */
        UNKNOWN(-1),

        /* Entitlement was purchased by user */
        PURCHASE(1),

        /* Entitlement for Discord Nitro subscription */
        PREMIUM_SUBSCRIPTION(2),

        /* Entitlement was gifted by developer */
        DEVELOPER_GIFT(3),

        /* Entitlement was purchased by a dev in application test mode */
        TEST_MODE_PURCHASE(4),

        /* Entitlement was granted when the SKU was free */
        FREE_PURCHASE(5),

        /* Entitlement was gifted by another user */
        USER_GIFT(6),

        /* Entitlement was claimed by user for free as a Nitro Subscriber */
        PREMIUM_PURCHASE(7),

        /* Represents a recurring subscription */
        APPLICATION_SUBSCRIPTION(8);

        /**
         * The underlying value as represented by Discord.
         */
        private final int value;

        /**
         * Constructs a {@code Type}.
         *
         * @param value The underlying value as represented by Discord.
         */
        Type(final int value) {
            this.value = value;
        }

        /**
         * Gets the underlying value as represented by Discord.
         *
         * @return The underlying value as represented by Discord.
         */
        public int getValue() {
            return this.value;
        }

        /**
         * Gets the type of Entitlement. It is guaranteed that invoking {@link #getValue()} from the returned enum will
         * equal ({@code ==}) the supplied {@code value}.
         *
         * @param value The underlying value as represented by Discord.
         * @return The type of Entitlement.
         */
        public static Type of(final int value) {
            switch (value) {
                case 1:
                    return PURCHASE;
                case 2:
                    return PREMIUM_SUBSCRIPTION;
                case 3:
                    return DEVELOPER_GIFT;
                case 4:
                    return TEST_MODE_PURCHASE;
                case 5:
                    return FREE_PURCHASE;
                case 6:
                    return USER_GIFT;
                case 7:
                    return PREMIUM_PURCHASE;
                case 8:
                    return APPLICATION_SUBSCRIPTION;
                default:
                    return UNKNOWN;
            }
        }
    }

}
