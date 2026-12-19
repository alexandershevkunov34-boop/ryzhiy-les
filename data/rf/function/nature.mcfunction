execute store result score @s rf run random value 1..12
execute if score @s rf matches 1 if biome ~ ~ ~ #minecraft:is_forest run playsound rf:wind ambient @s ^ ^4 ^-6 0.8 1
execute if score @s rf matches 2..3 if biome ~ ~ ~ #minecraft:is_forest run playsound rf:rustle ambient @s ^7 ^3 ^ 0.8 1
execute if score @s rf matches 1 if biome ~ ~ ~ #minecraft:is_taiga run playsound rf:wind ambient @s ^ ^4 ^-6 0.8 1
execute if score @s rf matches 2..3 if biome ~ ~ ~ #minecraft:is_taiga run playsound rf:rustle ambient @s ^7 ^3 ^ 0.8 1
execute if score @s rf matches 1 if biome ~ ~ ~ #minecraft:is_jungle run playsound rf:wind ambient @s ^ ^4 ^-6 0.8 1
execute if score @s rf matches 2..3 if biome ~ ~ ~ #minecraft:is_jungle run playsound rf:rustle ambient @s ^7 ^3 ^ 0.8 1
execute if score @s rf matches 1..2 if biome ~ ~ ~ minecraft:desert run playsound rf:wind ambient @s ^ ^4 ^-6 1 0.8
execute if score @s rf matches 1..2 if biome ~ ~ ~ #minecraft:is_savanna run playsound rf:wind ambient @s ^ ^4 ^-6 1 0.8
execute if score @s rf matches 1..2 if biome ~ ~ ~ #minecraft:is_badlands run playsound rf:wind ambient @s ^ ^4 ^-6 1 0.8
