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

import net.strokkur.tabsk.expressions.TabNameProperty;
import net.strokkur.tabsk.expressions.TabPrefixProperty;
import net.strokkur.tabsk.expressions.TabSuffixProperty;
import net.strokkur.tabsk.expressions.TabTagPrefixProperty;
import net.strokkur.tabsk.expressions.TabTagSuffixProperty;
import org.skriptlang.skript.addon.AddonModule;
import org.skriptlang.skript.addon.SkriptAddon;
import org.skriptlang.skript.docs.Origin;
import org.skriptlang.skript.registration.SyntaxRegistry;

import java.util.function.BiConsumer;

class TabSkriptAddon implements AddonModule {
  private final TabSkPlugin plugin;

  public TabSkriptAddon(final TabSkPlugin plugin) {
    this.plugin = plugin;
  }

  @Override
  public void load(final SkriptAddon addon) {
    final SyntaxRegistry registry = addon.syntaxRegistry();
    final Origin origin = AddonModule.origin(addon, this);

    this.plugin.infoMm("Registering properties:");

    this.register("name", TabNameProperty::register, registry, origin);
    this.register("prefix", TabPrefixProperty::register, registry, origin);
    this.register("suffix", TabSuffixProperty::register, registry, origin);
    this.register("tag prefix", TabTagPrefixProperty::register, registry, origin);
    this.register("tag suffix", TabTagSuffixProperty::register, registry, origin);
  }

  private void register(final String name, final BiConsumer<SyntaxRegistry, Origin> register, final SyntaxRegistry registry, final Origin origin) {
    this.plugin.infoMm("- TAB " + name);
    register.accept(registry, origin);
  }

  @Override
  public String name() {
    return "TAB properties";
  }
}
