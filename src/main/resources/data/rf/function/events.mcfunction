execute store result score @s rf run random value 1..150
execute if score @s rf matches 1 run playsound rf:monster ambient @s ^ ^ ^-8 1 1
execute if score @s rf matches 2 run playsound rf:static ambient @s ^6 ^ ^-4 0.7 1
execute if score @s rf matches 3 run playsound rf:wind ambient @s ^ ^ ^-8 0.8 1
execute if score @s rf matches 4..11 unless entity @e[tag=rf_shadow] run function rf:spawn
