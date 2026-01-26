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
import org.jspecify.annotations.Nullable;
import org.skriptlang.skript.docs.Origin;
import org.skriptlang.skript.registration.SyntaxRegistry;

@Name("TAB - Tag Suffix")
@Description("Get/set the TAB tag prefix of a player.")
@Examples({
  "set {_tagsuffix} to TAB tag prefix of player",
  "set {_tagsuffix} to player's TAB tag prefix",
  "set TAB tag prefix of player to \"&a%{_tagsuffix}%\"",
  "set player's TAB tag prefix to \"<gradient:red:gold:%{_tagsuffix}%\""
})
@Since("0.0.2")
public class TabTagSuffixProperty extends AbstractTabProperty {

  public static void register(SyntaxRegistry registry, Origin origin) {
    registry.register(
      SyntaxRegistry.EXPRESSION,
      PropertyExpression.infoBuilder(TabTagPrefixProperty.class, String.class, "TAB tag suffix", "player", false)
        .origin(origin)
        .supplier(TabTagPrefixProperty::new)
        .build()
    );
  }

  @Override
  protected @Nullable String get(final TabPlayer player) {
    return nameTagManager().getCustomSuffix(player);
  }

  @Override
  protected String getDefault(final TabPlayer player) {
    return player.getName();
  }

  @Override
  protected void set(final TabPlayer player, final @Nullable String value) {
    nameTagManager().setSuffix(player, value);
  }

  @Override
  protected String expression() {
    return "TAB tag suffix";
  }
}
