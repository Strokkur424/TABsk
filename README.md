# 🦆 TABsk [![](https://github.com/Strokkur424/TABsk/actions/workflows/build.yml/badge.svg)](https://github.com/Strokkur424/TABsk/actions/workflows/build.yml)

A simple Skript addon for interfacing with the TAB plugin.

<div style="display: flex;">
  <img alt="gradle" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/built-with/gradle_vector.svg">
  <img alt="java" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/built-with/java_vector.svg">
  <img alt="paper" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/supported/paper_vector.svg">
  <img alt="spigot" height="56" src="https://cdn.jsdelivr.net/npm/@intergrav/devins-badges@3/assets/cozy/unsupported/spigot_vector.svg">
</div>
<br/>

> [!caution]
> This plugin requires at least Skript version **2.14.0**.

> [!warning]
> TABsk does not expose many TAB features just yet. This project was created for a friend of mine, so it just contains
> the features he needed. If you require some feature exposed, feel free to open an issue!

## 🤺 Features

TABsk adds the following properties to the player object:

- `TAB name` -- The custom name of a player
- `TAB prefix` -- The custom prefix of a player
- `TAB suffix` -- The custom suffix of a player
- `TAB tag prefix` -- The custom tag prefix of a player
- `TAB tag suffix` -- The custom tag suffix of a player

## 🍄 Example usage:

```skript
command /setplayername <text>:
  trigger:
    set player's TAB name to arg-text
    set {_name} to player's TAB name
    send "Set the name to: %{_name}%"

command /setplayerprefix <text>:
  trigger:
    set player's TAB prefix to "%arg-text% "
    set {_name} to player's TAB prefix
    send "Set the prefix to: %{_name}%"

command /setplayersuffix <text>:
  trigger:
    set player's TAB suffix to " %arg-text%"
    set {_name} to player's TAB suffix
    send "Set the suffix to: %{_name}%"

command /setplayertagprefix <text>:
  trigger:
    set player's TAB tag prefix to "%arg-text% "
    set {_name} to player's TAB tag prefix
    send "Set the tag prefix to: %{_name}%"

command /setplayertagsuffix <text>:
  trigger:
    set player's TAB tag suffix to " %arg-text%"
    set {_name} to player's TAB tag suffix
    send "Set the tag suffix to: %{_name}%"
```
