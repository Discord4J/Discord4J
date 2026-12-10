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
package discord4j.core;

import discord4j.common.util.Snowflake;
import discord4j.core.event.domain.guild.GuildCreateEvent;
import discord4j.core.event.domain.interaction.ButtonInteractionEvent;
import discord4j.core.object.component.impl.layout.ActionRow;
import discord4j.core.object.component.impl.Button;
import discord4j.core.object.entity.Message;
import discord4j.core.object.entity.channel.TextChannel;
import reactor.core.publisher.Mono;

public class ExampleButtons {

    private static final String token = System.getenv("token");
    private static final String guildId = System.getenv("guildId");
    private static final String channelId = System.getenv("channelId");

    public static void main(String[] args) {
        DiscordClient.create(token)
                .withGateway(gw -> {
                    Mono<Message> sendMessage = gw.on(GuildCreateEvent.class)
                            .filter(e -> e.getGuild().getId().asString().equals(guildId))
                            .next()
                            .flatMap(e -> e.getGuild().getChannelById(Snowflake.of(channelId)))
                            .ofType(TextChannel.class)
                            .flatMap(channel -> channel.createMessage("Click some buttons!")
                            		.withComponents(
                                        ActionRow.of(
                                                //              ID,  label
                                                Button.primary("1").withLabel("1"),
                                                Button.primary("2").withLabel("2"),
                                                Button.primary("3").withLabel("3"),
                                                Button.primary("4").withLabel("4"),
                                                Button.primary("5").withLabel("5")
                                        ),
                                        ActionRow.of(
                                                Button.primary("6").withLabel("6"),
                                                Button.primary("7").withLabel("7"),
                                                Button.primary("8").withLabel("8"),
                                                Button.primary("9").withLabel("9"),
                                                Button.primary("10").withLabel("10")
                                        ),
                                        ActionRow.of(
                                                Button.primary("11").withLabel("11"),
                                                Button.primary("12").withLabel("12"),
                                                Button.primary("13").withLabel("13"),
                                                Button.primary("14").withLabel("14"),
                                                Button.primary("15").withLabel("15")
                                        ),
                                        ActionRow.of(
                                                Button.primary("16").withLabel("16"),
                                                Button.primary("17").withLabel("17"),
                                                Button.primary("18").withLabel("18"),
                                                Button.primary("19").withLabel("19"),
                                                Button.primary("20").withLabel("20")
                                        ),
                                        ActionRow.of(
                                                Button.primary("21").withLabel("21"),
                                                Button.primary("22").withLabel("22"),
                                                Button.primary("23").withLabel("23"),
                                                Button.primary("24").withLabel("24"),
                                                Button.primary("25").withLabel("25")
                                        )
                            	)
                            );

                    return sendMessage
                            .map(Message::getId)
                            .flatMapMany(buttonMessageId ->
                                    gw.on(ButtonInteractionEvent.class, event ->
                                            Mono.justOrEmpty(event.getInteraction().getMessage())
                                                .map(Message::getId)
                                                .filter(buttonMessageId::equals)
                                                .then(event.edit(spec -> spec.setContent(event.getCustomId())))
                                        )
                            )
                            .then();
                })
                .block();
    }
}
