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

import ch.njol.skript.classes.Changer;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;
import ch.njol.util.coll.CollectionUtils;
import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.nametag.NameTagManager;
import me.neznamy.tab.api.tablist.TabListFormatManager;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jspecify.annotations.Nullable;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

abstract class AbstractTabProperty extends SimpleExpression<String> {
  private @MonotonicNonNull Expression<Player> player;

  protected TabListFormatManager tabListManager() {
    return Objects.requireNonNull(TabAPI.getInstance().getTabListFormatManager());
  }

  protected NameTagManager nameTagManager() {
    return Objects.requireNonNull(TabAPI.getInstance().getNameTagManager());
  }

  protected abstract @Nullable String get(final TabPlayer player);

  protected abstract String getDefault(final TabPlayer player);

  protected abstract void set(final TabPlayer player, final @Nullable String value);

  protected abstract String expression();

  @Override
  public boolean init(Expression<?>[] exprs, int matchedPattern, Kleenean isDelayed, SkriptParser.ParseResult parseResult) {
    this.player = (Expression<Player>) exprs[0];
    return true;
  }

  @Override
  protected String @Nullable [] get(final Event event) {
    return Arrays.stream(this.player.getArray(event))
      .map(p -> TabAPI.getInstance().getPlayer(p.getUniqueId()))
      .filter(Objects::nonNull)
      .map(p -> Optional.ofNullable(this.get(p)).orElse(this.getDefault(p)))
      .toArray(String[]::new);
  }

  @Override
  public Class<?> @Nullable [] acceptChange(final Changer.ChangeMode mode) {
    return switch (mode) {
      case SET, RESET -> CollectionUtils.array(String.class);
      default -> null;
    };
  }

  @Override
  public void change(final Event event, final Object @Nullable [] delta, final Changer.ChangeMode mode) {
    final String name = delta != null ? (String) delta[0] : null;
    Arrays.stream(this.player.getArray(event))
      .map(p -> TabAPI.getInstance().getPlayer(p.getUniqueId()))
      .filter(Objects::nonNull)
      .forEach(p -> this.set(p, name));
  }

  @Override
  public boolean isSingle() {
    return this.player.isSingle();
  }

  @Override
  public Class<? extends String> getReturnType() {
    return String.class;
  }

  @Override
  public String toString(final @Nullable Event event, final boolean debug) {
    return this.expression() + " of " + this.player.toString(event, debug);
  }
}
