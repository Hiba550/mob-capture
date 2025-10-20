
data modify storage mobcapture:temp mob_type set from entity @s id

execute at @s run function mobcapture:capture/process
