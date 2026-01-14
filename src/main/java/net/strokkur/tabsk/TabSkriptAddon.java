package net.strokkur.tabsk;

import net.strokkur.tabsk.expressions.TabNameProperty;
import net.strokkur.tabsk.expressions.TabPrefixProperty;
import net.strokkur.tabsk.expressions.TabSuffixProperty;
import org.skriptlang.skript.addon.AddonModule;
import org.skriptlang.skript.addon.SkriptAddon;
import org.skriptlang.skript.docs.Origin;
import org.skriptlang.skript.registration.SyntaxRegistry;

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
    this.plugin.infoMm("- TAB name");
    TabNameProperty.register(registry, origin);
    this.plugin.infoMm("- TAB prefix");
    TabPrefixProperty.register(registry, origin);
    this.plugin.infoMm("- TAB suffix");
    TabSuffixProperty.register(registry, origin);
  }

  @Override
  public String name() {
    return "TAB properties";
  }
}
