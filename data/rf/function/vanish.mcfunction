playsound rf:vanish hostile @a[distance=..100] ~ ~ ~ 6 0.8
data merge entity @e[tag=rf_body,limit=1] {start_interpolation:0,interpolation_duration:60,background:0}
data merge entity @e[tag=rf_head,limit=1] {start_interpolation:0,interpolation_duration:60,background:0}
tag @e[tag=rf_shadow] add rf_fading
