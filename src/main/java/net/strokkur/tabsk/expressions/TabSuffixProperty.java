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
