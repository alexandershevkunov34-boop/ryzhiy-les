execute unless score @s rf_hp matches ..6 run damage @s 3 minecraft:mob_attack at ^ ^ ^-1
playsound minecraft:entity.player.attack.strong hostile @s ^ ^ ^-1 1 0.7
playsound rf:monster hostile @s ^ ^ ^-2 0.8 0.9
scoreboard players set @s rf_cd 6000
