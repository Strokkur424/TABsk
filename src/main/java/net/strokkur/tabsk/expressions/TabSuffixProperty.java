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

@Name("TAB - Name")
@Description("Get/set the TAB suffix of a player.")
@Examples({
  "set {_name} to TAB suffix of player",
  "set {_name} to player's TAB suffix",
  "set TAB suffix of player to \"&a%{_pname}%\"",
  "set player's TAB suffix to \"<gradient:red:gold:%{_pname}%\""
})
@Since("0.0.1")
public class TabSuffixProperty extends AbstractTabProperty {

  public static void register(SyntaxRegistry registry, Origin origin) {
    registry.register(
      SyntaxRegistry.EXPRESSION,
      PropertyExpression.infoBuilder(TabSuffixProperty.class, String.class, "TAB suffix", "player", false)
        .origin(origin)
        .supplier(TabSuffixProperty::new)
        .build()
    );
  }

  @Override
  protected @Nullable String get(final TabListFormatManager manager, final TabPlayer player) {
    return manager.getCustomSuffix(player);
  }

  @Override
  protected String getDefault(final TabPlayer player) {
    return "<none>";
  }

  @Override
  protected void set(final TabListFormatManager manager, final TabPlayer player, final @Nullable String value) {
    manager.setSuffix(player, value);
  }

  @Override
  protected String expression() {
    return "TAB suffix";
  }
}
