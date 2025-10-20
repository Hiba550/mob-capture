execute if entity @a[distance=..10] positioned ~-2 ~-2 ~-2 as @e[type=#mobcapture:capturable,dx=4,dy=4,dz=4,limit=1,sort=nearest] run function mobcapture:capture/store_and_process

execute if entity @a[distance=..10] positioned ~-2 ~-2 ~-2 if entity @e[type=#mobcapture:capturable,dx=4,dy=4,dz=4] run kill @s
