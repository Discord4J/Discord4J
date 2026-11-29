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
package discord4j.rest.request;

import discord4j.rest.route.Route;
import discord4j.rest.util.MultipartRequest;
import org.junit.jupiter.api.Test;
import reactor.util.function.Tuples;

import java.io.ByteArrayInputStream;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RequestStreamTest {

    private static DiscordWebRequest requestWithBody(Object body) {
        DiscordWebRequest request = new DiscordWebRequest(Route.post("/channels/{0}/messages"), "1");
        if (body != null) {
            request.body(body);
        }
        return request;
    }

    @Test
    public void multipartRequestWithFilesIsFileUpload() {
        MultipartRequest<Object> multipartRequest = MultipartRequest.ofEmptyRequestAndFiles(
                Collections.singletonList(Tuples.of("file.txt", new ByteArrayInputStream(new byte[0]))));

        assertTrue(RequestStream.isFileUpload(requestWithBody(multipartRequest)));
    }

    @Test
    public void multipartRequestWithoutFilesIsNotFileUpload() {
        MultipartRequest<Object> multipartRequest = MultipartRequest.ofRequest("payload");

        assertFalse(RequestStream.isFileUpload(requestWithBody(multipartRequest)));
    }

    @Test
    public void plainBodyIsNotFileUpload() {
        assertFalse(RequestStream.isFileUpload(requestWithBody("payload")));
    }

    @Test
    public void nullBodyIsNotFileUpload() {
        assertFalse(RequestStream.isFileUpload(requestWithBody(null)));
    }
}
