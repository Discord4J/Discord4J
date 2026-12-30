package discord4j.core.object.entity;

import discord4j.common.util.Snowflake;
import discord4j.core.GatewayDiscordClient;
import discord4j.core.spec.StageInstanceEditSpec;
import discord4j.core.util.EntityUtil;
import discord4j.discordjson.json.StageInstanceData;
import discord4j.discordjson.json.UpdateUserVoiceStateRequest;
import discord4j.rest.entity.RestStageInstance;
import org.jspecify.annotations.Nullable;
import reactor.core.publisher.Mono;

import java.util.Objects;
import java.util.Optional;

/** A Discord stage instance. */
public final class StageInstance implements Entity {

    private final GatewayDiscordClient gateway;
    private final StageInstanceData data;
    private final RestStageInstance rest;

    /**
     * Constructs a {@code StageInstance} with an associated {@link GatewayDiscordClient} and Discord data.
     *
     * @param gateway The {@link GatewayDiscordClient} associated to this object, must be non-null.
     * @param data The raw stage instance data as represented by Discord, must be non-null.
     */
    public StageInstance(final GatewayDiscordClient gateway, final StageInstanceData data) {
        this.gateway = gateway;
        this.data = data;
        this.rest = RestStageInstance.create(gateway.rest(), Snowflake.of(data.channelId()));
    }

    /**
     * Requests to edit this stage instance.
     *
     * @param spec an immutable object that specifies how to edit this stage instance
     * @return A {@link Mono} where, upon successful completion, emits the edited {@link StageInstance}. If an error is received,
     * it is emitted through the {@code Mono}.
     */
    public Mono<StageInstance> edit(final StageInstanceEditSpec spec) {
        Objects.requireNonNull(spec);
        return Mono.defer(() -> this.rest.edit(spec.asRequest(), spec.reason())
                .map(bean -> new StageInstance(this.getClient(), bean)));
    }

    /**
     * Requests to invite the specified {@code member} to the speakers of the stage channel associated with this
     * stage instance.
     *
     * @param member The member to invite to the stage speakers
     * @return A {@link Mono} where, upon successful completion, emits nothing; indicating that the specified
     * {@code member} has been invited to the speakers of the stage channel associated with this stage instance.
     * If an error is received, it is emitted through the {@code Mono}.
     */
    public Mono<Void> inviteMemberToStageSpeakers(final Member member) {
        return Mono.defer(() -> this.getClient().getRestClient().getGuildService()
                .modifyOthersVoiceState(member.getGuildId().asLong(), member.getId().asLong(),
                        UpdateUserVoiceStateRequest.builder().suppress(false).build()));
    }

    /**
     * Requests to move the specified {@code member} to the audience of the stage channel associated with this
     * stage instance.
     *
     * @param member The member to move to the stage audience
     * @return A {@link Mono} where, upon successful completion, emits nothing; indicating that the specified
     * {@code member} has been moved to the audience of the stage channel associated with this stage instance.
     * If an error is received, it is emitted through the {@code Mono}.
     */
    public Mono<Void> moveMemberToStageAudience(final Member member) {
        return Mono.defer(() -> this.getClient().getRestClient().getGuildService()
                .modifyOthersVoiceState(member.getGuildId().asLong(), member.getId().asLong(),
                        UpdateUserVoiceStateRequest.builder().suppress(true).build()));
    }

    @Override
    public GatewayDiscordClient getClient() {
        return this.gateway;
    }

    /**
     * Gets the data of the stage instance.
     *
     * @return The data of the stage instance.
     */
    public StageInstanceData getData() {
        return this.data;
    }

    /**
     * Gets the stage instance ID.
     *
     * @return The stage instance ID.
     */
    @Override
    public Snowflake getId() {
        return Snowflake.of(this.getData().id());
    }

    /**
     * Gets the ID of the scheduled event for this Stage instance.
     *
     * @return The ID of the scheduled event for this Stage instance, or an empty {@link Optional}
     * if there is no scheduled event associated with this Stage instance.
     */
    public Optional<Snowflake> getGuildScheduledEventId() {
        return this.getData().guildScheduledEventId().map(Snowflake::of);
    }

    /**
     * Gets the channel ID associated to this stage instance.
     *
     * @return The channel ID associated to this stage instance.
     */
    public Snowflake getChannelId() {
        return Snowflake.of(this.getData().channelId());
    }

    /**
     * Gets the privacy level of the stage instance.
     *
     * @return The privacy level of the stage instance
     */
    public PrivacyLevel getPrivacyLevel() {
        return PrivacyLevel.of(this.getData().privacyLevel());
    }

    @Override
    public boolean equals(final @Nullable Object obj) {
        return EntityUtil.equals(this, obj);
    }

    @Override
    public int hashCode() {
        return EntityUtil.hashCode(this);
    }

    @Override
    public String toString() {
        return "StageInstance{" +
            "data=" + this.data +
            '}';
    }

    public enum PrivacyLevel {
        UNKNOWN(-1),
        /**
         * The stage instance is visible publicly, such as in Stage Discovery.
         */
        PUBLIC(1),
        /**
         * The stage instance is visible only to guild members.
         */
        GUILD_ONLY(2);

        private final int value;

        PrivacyLevel(final int value) {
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
         * Gets the {@link PrivacyLevel} corresponding to the given value.
         *
         * @param value The underlying value as represented by Discord
         * @return The {@link PrivacyLevel} corresponding to the given value, or {@link PrivacyLevel#UNKNOWN} if the value is not recognized
         */
        public static PrivacyLevel of(final int value) {
            switch (value) {
                case 1: return PrivacyLevel.PUBLIC;
                case 2: return PrivacyLevel.GUILD_ONLY;
                default: return PrivacyLevel.UNKNOWN;
            }
        }
    }
}
