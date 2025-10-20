execute as @e[type=#mobcapture:capturable,distance=..5,limit=1,sort=nearest] at @s run function mobcapture:capture/process

execute unless entity @e[type=#mobcapture:capturable,distance=..5] run tellraw @s ["",{"text":"✖ No capturable mob nearby (5 block range)","color":"yellow"}]
