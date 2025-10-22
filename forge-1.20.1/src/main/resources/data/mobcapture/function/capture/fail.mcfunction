particle angry_villager ~ ~1 ~ 0.3 0.3 0.3 0 5 force
playsound block.glass.break ambient @a[distance=..10] ~ ~ ~ 0.5 0.8

execute as @p[distance=..10] run function mobcapture:capture/fail_message

tag @s remove mc.target
