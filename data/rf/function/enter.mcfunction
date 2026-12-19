tag @s add rf_in
playsound rf:enter ambient @s ~ ~ ~ 1 0.6
execute unless score @s rf_cd matches 1.. store result score @s rf run random value 1..8
execute unless score @s rf_cd matches 1.. if score @s rf matches 1 store result score @s rf_hit run random value 60..300
