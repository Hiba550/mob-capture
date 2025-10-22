execute as @e[tag=mc.hit_by_snowball] at @s run function mobcapture:capture/process
tag @e[tag=mc.hit_by_snowball] remove mc.hit_by_snowball
tag @a remove mc.capturing
