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
