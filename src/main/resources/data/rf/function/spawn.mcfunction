execute store result score @s rf run random value 1..4
execute if score @s rf matches 1 rotated ~70 0 positioned ^ ^ ^56 if loaded ~ ~ ~ positioned over motion_blocking_no_leaves run function rf:summon
execute if score @s rf matches 2 rotated ~-70 0 positioned ^ ^ ^56 if loaded ~ ~ ~ positioned over motion_blocking_no_leaves run function rf:summon
execute if score @s rf matches 3 rotated ~150 0 positioned ^ ^ ^56 if loaded ~ ~ ~ positioned over motion_blocking_no_leaves run function rf:summon
execute if score @s rf matches 4 rotated ~-150 0 positioned ^ ^ ^56 if loaded ~ ~ ~ positioned over motion_blocking_no_leaves run function rf:summon
