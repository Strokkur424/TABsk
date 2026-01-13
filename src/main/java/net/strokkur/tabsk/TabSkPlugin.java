package net.strokkur.tabsk;

import ch.njol.skript.Skript;
import ch.njol.skript.classes.ClassInfo;
import ch.njol.skript.registrations.Classes;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;
import net.strokkur.tabsk.expressions.SetCustomTabName;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.skriptlang.skript.addon.SkriptAddon;
import org.skriptlang.skript.lang.properties.Property;
import org.skriptlang.skript.lang.properties.handlers.base.ExpressionPropertyHandler;

@SuppressWarnings("UnstableApiUsage")
public class TabSkPlugin extends JavaPlugin {
  @Override
  public void onEnable() {
    this.infoMm("Registering properties:");
    final SkriptAddon addon = Skript.instance().registerAddon(this.getClass(), "TABsk");

    this.infoMm("- tab name");
    //noinspection unchecked
    ((ClassInfo<Player>) Classes.getClassInfo("player"))
      .property(
        Property.of(
          "tab name",
          "A player's display name in TAB.",
          "0.0.1",
          addon,
          ExpressionPropertyHandler.class
        ),
        "A player's TAB display name.",
        addon,
        new SetCustomTabName()
      );
  }

  private void infoMm(final String miniMessage) {
    ComponentLogger.logger("").info(MiniMessage.miniMessage().deserialize(
      "<dark_gray>[<green>TABsk</green>]</dark_gray> " + miniMessage
    ));
  }
}
