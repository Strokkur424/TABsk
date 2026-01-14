/*
 * TABsk  Skript addon for the TAB plugin
 * Copyright (C) 2026  Strokkur24
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <https://www.gnu.org/licenses/>.
 */
package net.strokkur.tabsk.expressions;

import ch.njol.skript.doc.Description;
import ch.njol.skript.doc.Examples;
import ch.njol.skript.doc.Name;
import ch.njol.skript.doc.Since;
import ch.njol.skript.expressions.base.PropertyExpression;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.tablist.TabListFormatManager;
import org.jspecify.annotations.Nullable;
import org.skriptlang.skript.docs.Origin;
import org.skriptlang.skript.registration.SyntaxRegistry;

@Name("TAB - Prefix")
@Description("Get/set the TAB prefix of a player.")
@Examples({
  "set {_name} to TAB prefix of player",
  "set {_name} to player's TAB prefix",
  "set TAB prefix of player to \"&a%{_pname}%\"",
  "set player's TAB prefix to \"<gradient:red:gold:%{_pname}%\""
})
@Since("0.0.1")
public class TabPrefixProperty extends AbstractTabProperty {

  public static void register(SyntaxRegistry registry, Origin origin) {
    registry.register(
      SyntaxRegistry.EXPRESSION,
      PropertyExpression.infoBuilder(TabPrefixProperty.class, String.class, "TAB prefix", "player", false)
        .origin(origin)
        .supplier(TabPrefixProperty::new)
        .build()
    );
  }

  @Override
  protected @Nullable String get(final TabListFormatManager manager, final TabPlayer player) {
    return manager.getCustomPrefix(player);
  }

  @Override
  protected String getDefault(final TabPlayer player) {
    return "<none>";
  }

  @Override
  protected void set(final TabListFormatManager manager, final TabPlayer player, final @Nullable String value) {
    manager.setPrefix(player, value);
  }

  @Override
  protected String expression() {
    return "TAB prefix";
  }
}
