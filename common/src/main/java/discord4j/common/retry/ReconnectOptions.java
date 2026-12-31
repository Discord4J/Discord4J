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

package discord4j.common.retry;

import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;
import reactor.util.retry.Retry;
import reactor.util.retry.RetryBackoffSpec;

import java.time.Duration;
import java.util.Objects;
import java.util.function.Supplier;

/**
 * A configuration object to customize the gateway reconnection policy.
 */
public class ReconnectOptions {

    public static final Supplier<Scheduler> DEFAULT_BACKOFF_SCHEDULER = () ->
            Schedulers.newParallel("d4j-backoff", Schedulers.DEFAULT_POOL_SIZE, true);

    private final Duration firstBackoff;
    private final Duration maxBackoffInterval;
    private final long maxRetries;
    private final Scheduler backoffScheduler;
    private final double jitterFactor;

    protected ReconnectOptions(final Builder builder) {
        this.firstBackoff = Objects.requireNonNull(builder.firstBackoff, "firstBackoff");
        this.maxBackoffInterval = Objects.requireNonNull(builder.maxBackoffInterval, "maxBackoffInterval");
        if (this.maxBackoffInterval.compareTo(this.firstBackoff) < 0) {
            throw new IllegalArgumentException("maxBackoffInterval must be at least the same as firstBackoff");
        }
        this.maxRetries = builder.maxRetries;
        this.backoffScheduler = builder.backoffScheduler == null
                ? DEFAULT_BACKOFF_SCHEDULER.get()
                : builder.backoffScheduler;
        this.jitterFactor = builder.jitterFactor;
    }

    /**
     * Create a default {@link ReconnectOptions}.
     *
     * @return a new reconnect options configured with all defaults
     */
    public static ReconnectOptions create() {
        return new Builder().build();
    }

    /**
     * Create a new builder for {@link ReconnectOptions}.
     *
     * @return a new builder
     */
    public static ReconnectOptions.Builder builder() {
        return new Builder();
    }

    /**
     * Converts this configuration directly into a reactor-core {@link RetryBackoffSpec}.
     * <p>
     * The retry count resets whenever the source emits an element. When retries are exhausted, the last source error
     * is propagated. Every error is retried: callers must add a {@code filter} to exclude fatal ones.
     * Note that calling {@code filter} replaces any filter previously set on the returned spec.
     *
     * @return a new retry spec
     */
    public RetryBackoffSpec toRetrySpec() {
        return Retry.backoff(this.getMaxRetries(), this.getFirstBackoff())
                .maxBackoff(this.getMaxBackoffInterval())
                .jitter(this.getJitterFactor())
                .scheduler(this.getBackoffScheduler())
                .transientErrors(true)
                .onRetryExhaustedThrow((spec, signal) -> signal.failure());
    }

    public static class Builder {

        private Duration firstBackoff = Duration.ofSeconds(2);
        private Duration maxBackoffInterval = Duration.ofSeconds(30);
        private long maxRetries = Long.MAX_VALUE;
        private Scheduler backoffScheduler = null;
        private double jitterFactor = 0.5d;

        protected Builder() {
        }

        /**
         * Set the first {@link Duration} to be applied when computing a backoff. Defaults to 2 seconds.
         *
         * @param firstBackoff the minimum duration to be applied as backoff
         * @return this builder
         */
        public Builder setFirstBackoff(final Duration firstBackoff) {
            if (firstBackoff.minus(Duration.ofSeconds(2)).isNegative()) {
                throw new IllegalArgumentException("firstBackoff duration must be at least 2 seconds");
            }
            this.firstBackoff = firstBackoff;
            return this;
        }

        /**
         * Set the maximum {@link Duration} to be applied when computing a backoff. Defaults to 30 seconds.
         *
         * @param maxBackoffInterval the maximum duration to be applied as backoff
         * @return this builder
         */
        public Builder setMaxBackoffInterval(final Duration maxBackoffInterval) {
            this.maxBackoffInterval = maxBackoffInterval;
            return this;
        }

        /**
         * Set the maximum number of iterations to retry before rethrowing the error as exhausted attempts. Defaults
         * to Long.MAX_VALUE (unlimited retries).
         *
         * @param maxRetries the maximum number of retries
         * @return this builder
         */
        public Builder setMaxRetries(final long maxRetries) {
            if (maxRetries < 0) {
                throw new IllegalArgumentException("maxRetries must be a positive integer");
            }
            this.maxRetries = maxRetries;
            return this;
        }

        /**
         * Set the {@link Scheduler} to be used when building delayed sequences as backoff. Defaults to dedicated
         * parallel scheduler {@link #DEFAULT_BACKOFF_SCHEDULER}.
         *
         * @param backoffScheduler a reactor scheduler used for backoff delays
         * @return this builder
         */
        public Builder setBackoffScheduler(final Scheduler backoffScheduler) {
            this.backoffScheduler = backoffScheduler;
            return this;
        }

        /**
         * Set a jitter factor for exponential backoff that adds randomness to each backoff. Defaults to {@code 0.5}
         * (a jitter of at most 50% of the computed delay)
         *
         * @param jitterFactor the new jitter factor as a {@code double} between {@code 0d} and {@code 1d}
         * @return this builder
         */
        public Builder setJitterFactor(final double jitterFactor) {
            if (jitterFactor < 0d || jitterFactor > 1d) {
                throw new IllegalArgumentException("Invalid jitter factor value");
            }
            this.jitterFactor = jitterFactor;
            return this;
        }

        public ReconnectOptions build() {
            return new ReconnectOptions(this);
        }
    }

    /**
     * Return the minimum backoff duration.
     *
     * @return minimum backoff duration
     */
    public Duration getFirstBackoff() {
        return this.firstBackoff;
    }

    /**
     * Return the maximum backoff duration.
     *
     * @return maximum backoff duration
     */
    public Duration getMaxBackoffInterval() {
        return this.maxBackoffInterval;
    }

    /**
     * Return the maximum number of retries.
     *
     * @return maximum number of retries
     */
    public long getMaxRetries() {
        return this.maxRetries;
    }

    /**
     * Return the scheduler used for backoff delays.
     *
     * @return backoff scheduler
     */
    public Scheduler getBackoffScheduler() {
        return this.backoffScheduler;
    }

    /**
     * Return the jitter factor for exponential backoff.
     *
     * @return jitter factor
     */
    public double getJitterFactor() {
        return this.jitterFactor;
    }
}
