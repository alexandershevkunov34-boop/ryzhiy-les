execute if entity @e[tag=rf_shadow,tag=!rf_fading,distance=..1.5] as @e[tag=rf_shadow,tag=!rf_fading,distance=..1.5,limit=1] at @s run return run function rf:vanish
execute unless block ~ ~ ~ #rf:see_through run return 0
execute if entity @s[distance=..96] positioned ^ ^ ^1 run function rf:ray
