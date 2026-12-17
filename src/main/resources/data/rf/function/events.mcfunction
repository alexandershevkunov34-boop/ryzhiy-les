execute store result score @s rf run random value 1..150
execute if score @s rf matches 1 run playsound rf:monster ambient @s ^ ^ ^-8 1 1
execute if score @s rf matches 2 run playsound rf:static ambient @s ^6 ^ ^-4 0.7 1
execute if score @s rf matches 4..11 unless entity @e[tag=rf_shadow] run function rf:spawn
execute store result score @s rf run random value 1..40
execute if score @s rf matches 1..4 run playsound rf:wind ambient @s ^ ^4 ^-6 0.8 1
execute if score @s rf matches 5 run playsound rf:rustle ambient @s ^7 ^2 ^ 0.8 1
execute if score @s rf matches 6 run playsound rf:crack ambient @s ^-9 ^ ^-5 0.8 1
execute if score @s rf matches 7 run playsound rf:hum ambient @s ^ ^ ^10 0.8 1
execute if score @s rf matches 8 run playsound rf:rustle ambient @s ^-6 ^3 ^4 0.8 1
