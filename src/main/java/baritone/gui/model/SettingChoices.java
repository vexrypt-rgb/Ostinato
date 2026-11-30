/*
 * This file is part of Baritone.
 *
 * Baritone is free software: you can redistribute it and/or modify
 * it under the terms of the GNU Lesser General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * Baritone is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU Lesser General Public License for more details.
 *
 * You should have received a copy of the GNU Lesser General Public License
 * along with Baritone.  If not, see <https://www.gnu.org/licenses/>.
 */

package baritone.gui.model;

/**
 * Ostinato: closed value lists the settings screen draws as a dropdown. A name that returns null stays a text field.
 */
public final class SettingChoices {

    private SettingChoices() {}

    public static String[] of(String name) {
        if ("pathHudAnchor".equals(name)) {
            return new String[]{"RIGHT", "LEFT", "TOP_RIGHT", "TOP_LEFT"};
        }
        if ("guiTheme".equals(name)) {
            return new String[]{"classic", "singularity"};
        }
        if ("acsHudAnchor".equals(name)) {
            return new String[]{"TOP_LEFT", "LEFT", "TOP_RIGHT", "RIGHT"};
        }
        if ("pvpAutotuneMode".equals(name)) {
            return new String[]{"coordinate", "spsa"};
        }
        if ("trainingModel".equals(name)) {
            return new String[]{"heuristic"};
        }
        return null;
    }
}
