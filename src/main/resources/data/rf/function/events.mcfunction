execute store result score @s rf run random value 1..60
execute if score @s rf matches 1 run playsound rf:monster ambient @s ^ ^ ^-10 1 0.7
execute if score @s rf matches 2 run playsound rf:door ambient @s ^8 ^ ^-6 1 0.5
execute if score @s rf matches 3 run playsound rf:step ambient @s ^ ^ ^-3 1 0.6
execute if score @s rf matches 4..6 unless entity @e[tag=rf_shadow] run function rf:spawn
execute if score @s rf matches 7 run playsound rf:amb_wind ambient @s ^-8 ^ ^-8 0.8 0.50
execute if score @s rf matches 8 run playsound rf:amb_drone ambient @s ^0 ^ ^-8 0.8 0.65
execute if score @s rf matches 9 run playsound rf:amb_cave ambient @s ^8 ^ ^-8 0.8 0.80
execute if score @s rf matches 10 run playsound rf:amb_deep ambient @s ^-8 ^ ^-8 0.8 0.50
execute if score @s rf matches 11 run playsound rf:amb_curse ambient @s ^0 ^ ^-8 0.8 0.65
execute if score @s rf matches 12 run playsound rf:amb_wings ambient @s ^8 ^ ^-8 0.8 0.80
execute if score @s rf matches 13 run playsound rf:amb_portal ambient @s ^-8 ^ ^-8 0.8 0.50
execute if score @s rf matches 14 run playsound rf:amb_breath ambient @s ^0 ^ ^-8 0.8 0.65
execute if score @s rf matches 15 run playsound rf:amb_chest ambient @s ^8 ^ ^-8 0.8 0.80
execute if score @s rf matches 16 run playsound rf:amb_water ambient @s ^-8 ^ ^-8 0.8 0.50
