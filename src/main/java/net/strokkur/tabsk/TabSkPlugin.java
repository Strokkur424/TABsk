package net.strokkur.tabsk;

import ch.njol.skript.Skript;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.plugin.java.JavaPlugin;
import org.skriptlang.skript.addon.SkriptAddon;

public class TabSkPlugin extends JavaPlugin {
  @Override
  public void onEnable() {
    this.infoMm("Registering properties:");
    final SkriptAddon addon = Skript.instance().registerAddon(this.getClass(), "TABsk");
    addon.loadModules(new TabSkriptAddon(this));
  }

  public void infoMm(final String miniMessage) {
    ComponentLogger.logger("").info(MiniMessage.miniMessage().deserialize(
      "<dark_gray>[<green>TABsk</green>]</dark_gray> " + miniMessage
    ));
  }
}
