execute as @a[gamemode=!spectator] at @s if biome ~ ~ ~ minecraft:old_growth_birch_forest unless entity @s[tag=rf_in] run function rf:enter
execute as @a[tag=rf_in] at @s unless biome ~ ~ ~ minecraft:old_growth_birch_forest run tag @s remove rf_in
execute as @a[gamemode=!spectator] at @s anchored eyes positioned ^ ^ ^1 if entity @e[tag=rf_shadow,tag=!rf_fading,distance=..96] run function rf:ray
execute as @e[tag=rf_shadow,tag=!rf_fading] at @s if entity @a[distance=..16] run function rf:vanish
scoreboard players add @e[tag=rf_fading] rf_fade 1
kill @e[tag=rf_fading,scores={rf_fade=60..}]
scoreboard players remove @a[scores={rf_cd=1..}] rf_cd 1
scoreboard players remove @a[scores={rf_hit=1..}] rf_hit 1
execute as @a[scores={rf_hit=0},tag=rf_in,gamemode=!spectator] at @s run function rf:hit
scoreboard players reset @a[scores={rf_hit=0}] rf_hit
