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
package net.strokkur.tabsk;

import ch.njol.skript.Skript;
import ch.njol.skript.util.Version;
import net.kyori.adventure.text.logger.slf4j.ComponentLogger;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.plugin.java.JavaPlugin;
import org.skriptlang.skript.addon.SkriptAddon;

@SuppressWarnings("UnstableApiUsage")
public class TabSkPlugin extends JavaPlugin {
  private static final ComponentLogger LOGGER = ComponentLogger.logger("");

  @Override
  public void onEnable() {
    this.infoMm("Version: {} // Created by {}",
      this.getPluginMeta().getVersion(),
      String.join(" & ", this.getPluginMeta().getAuthors())
    );

    final Version skriptVersion = Skript.getVersion();
    if (skriptVersion.getMajor() < 2 || (skriptVersion.getMajor() == 2 && skriptVersion.getMinor() < 14)) {
      this.errorMm("<red>TABsk is not compatible with Skript versions below 2.14.0, it will disable itself.");
      this.getServer().getPluginManager().disablePlugin(this);
      return;
    }

    final SkriptAddon addon = Skript.instance().registerAddon(this.getClass(), "TABsk");
    addon.loadModules(new TabSkriptAddon(this));
  }

  @Override
  public void onDisable() {
    this.infoMm("Goodbye!");
  }

  public void infoMm(final String format, final Object... args) {
    LOGGER.info(MiniMessage.miniMessage().deserialize(
      "<dark_gray>[<green>TABsk</green>]</dark_gray> " + format
    ), args);
  }

  public void errorMm(final String format, final Object... args) {
    LOGGER.error(MiniMessage.miniMessage().deserialize(
      "<dark_gray>[<green>TABsk</green>]</dark_gray> " + format
    ), args);
  }
}
