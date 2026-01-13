package net.strokkur.tabsk.expressions;

import ch.njol.skript.classes.Changer;
import ch.njol.util.coll.CollectionUtils;
import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.TabPlayer;
import me.neznamy.tab.api.tablist.TabListFormatManager;
import org.bukkit.entity.Player;
import org.jspecify.annotations.Nullable;
import org.skriptlang.skript.bukkit.base.types.PlayerClassInfo;
import org.skriptlang.skript.lang.properties.handlers.base.ExpressionPropertyHandler;

import java.util.Objects;
import java.util.Optional;

/// @see PlayerClassInfo
@SuppressWarnings("UnstableApiUsage")
public class SetCustomTabName implements ExpressionPropertyHandler<Player, String> {
  @Override
  public @Nullable String convert(final Player player) {
    return Optional.ofNullable(TabAPI.getInstance().getPlayer(player.getUniqueId()))
      .map(TabPlayer::getName)
      .orElse(null);
  }

  @Override
  public Class<?> @Nullable [] acceptChange(final Changer.ChangeMode mode) {
    return switch (mode) {
      case SET, RESET -> CollectionUtils.array(String.class);
      default -> null;
    };
  }

  @Override
  public void change(final Player player, final Object @Nullable [] delta, final Changer.ChangeMode mode) {
    final TabListFormatManager manager = TabAPI.getInstance().getTabListFormatManager();
    Objects.requireNonNull(manager);

    Optional.ofNullable(TabAPI.getInstance().getPlayer(player.getUniqueId()))
      .ifPresent(tabPlayer -> {
        final String name = delta != null ? (String) delta[0] : null;
        manager.setName(tabPlayer, name);
      });
  }

  @Override
  public Class<String> returnType() {
    return String.class;
  }
}
