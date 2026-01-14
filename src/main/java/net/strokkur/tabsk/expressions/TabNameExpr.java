package net.strokkur.tabsk.expressions;

import ch.njol.skript.classes.Changer;
import ch.njol.skript.doc.Description;
import ch.njol.skript.doc.Examples;
import ch.njol.skript.doc.Name;
import ch.njol.skript.doc.Since;
import ch.njol.skript.expressions.base.PropertyExpression;
import ch.njol.skript.lang.Expression;
import ch.njol.skript.lang.SkriptParser;
import ch.njol.skript.lang.util.SimpleExpression;
import ch.njol.util.Kleenean;
import ch.njol.util.coll.CollectionUtils;
import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.tablist.TabListFormatManager;
import org.bukkit.entity.Player;
import org.bukkit.event.Event;
import org.checkerframework.checker.nullness.qual.MonotonicNonNull;
import org.jspecify.annotations.Nullable;
import org.skriptlang.skript.docs.Origin;
import org.skriptlang.skript.registration.SyntaxRegistry;

import java.util.Arrays;
import java.util.Objects;
import java.util.Optional;

@Name("TAB - Name")
@Description("Get/set the TAB name of a player.")
@Examples({
  "set {_name} to TAB name of player",
  "set {_name} to player's TAB name",
  "set TAB name of player to \"&a%{_pname}%\"",
  "set player's TAB name to \"<gradient:red:gold:%{_pname}%\""
})
@Since("0.0.1")
public class TabNameExpr extends SimpleExpression<String> {
  private @MonotonicNonNull Expression<Player> player;
  private final TabListFormatManager manager = Objects.requireNonNull(TabAPI.getInstance().getTabListFormatManager());

  public static void register(SyntaxRegistry registry, Origin origin) {
    registry.register(
      SyntaxRegistry.EXPRESSION,
      PropertyExpression.infoBuilder(TabNameExpr.class, String.class, "TAB name", "player", false)
        .origin(origin)
        .supplier(TabNameExpr::new)
        .build()
    );
  }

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
      .map(p -> Optional.ofNullable(manager.getCustomName(p)).orElse(p.getName()))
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
      .forEach(p -> manager.setName(p, name));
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
    return "custom TAB name of " + this.player.toString(event, debug);
  }
}
