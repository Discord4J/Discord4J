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
package discord4j.core.object.component.impl.data;

public enum MenuActionItemStyle {

    UNKNOWN(-1),
    DEFAULT(1),
    DANGER(2),
    LINK(3);

    private final int value;

    MenuActionItemStyle(int value) {
        this.value = value;
    }

    public int getValue() {
        return this.value;
    }

    public static MenuActionItemStyle of(int value) {
        switch (value) {
            case 1:
                return MenuActionItemStyle.DEFAULT;
            case 2:
                return MenuActionItemStyle.DANGER;
            case 3:
                return MenuActionItemStyle.LINK;
            default:
                return MenuActionItemStyle.UNKNOWN;
        }
    }

}
