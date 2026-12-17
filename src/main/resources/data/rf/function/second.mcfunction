schedule function rf:second 1s replace
scoreboard players add @e[tag=rf_shadow] rf_life 1
kill @e[tag=rf_shadow,scores={rf_life=45..}]
execute as @a[tag=rf_in] at @s run function rf:events
execute as @a at @s positioned over motion_blocking_no_leaves if entity @s[distance=..10] at @s run function rf:nature
