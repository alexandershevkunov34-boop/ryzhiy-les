execute as @a[gamemode=!spectator] at @s if biome ~ ~ ~ minecraft:old_growth_birch_forest unless entity @s[tag=rf_in] run function rf:enter
execute as @a[tag=rf_in] at @s unless biome ~ ~ ~ minecraft:old_growth_birch_forest run tag @s remove rf_in
execute as @a[gamemode=!spectator] at @s anchored eyes positioned ^ ^ ^1 if entity @e[tag=rf_shadow,distance=..96] run function rf:ray
execute as @e[tag=rf_shadow] at @s if entity @a[distance=..16] run function rf:vanish
