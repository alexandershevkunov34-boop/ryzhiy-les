summon minecraft:block_display ~ ~1.5 ~ {Tags:["rf_shadow","rf_body"],block_state:{Name:"minecraft:black_concrete"},brightness:{sky:0,block:0},view_range:3f,transformation:{left_rotation:[0f,0f,0f,1f],right_rotation:[0f,0f,0f,1f],translation:[-0.35f,-1.5f,-0.15f],scale:[0.7f,2.2f,0.3f]}}
summon minecraft:block_display ~ ~1.5 ~ {Tags:["rf_shadow","rf_head"],block_state:{Name:"minecraft:black_concrete"},brightness:{sky:0,block:0},view_range:3f,transformation:{left_rotation:[0f,0f,0f,1f],right_rotation:[0f,0f,0f,1f],translation:[-0.3f,0.7f,-0.25f],scale:[0.6f,0.6f,0.5f]}}
execute as @e[tag=rf_shadow] at @s run tp @s ~ ~ ~ facing entity @p feet
execute as @e[tag=rf_shadow] at @s run tp @s ~ ~ ~ ~ 0
