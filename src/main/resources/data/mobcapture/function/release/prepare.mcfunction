# Clear old data first
data remove storage mobcapture:release mob_type

# Get mob type from the thrown orb's item data
data modify storage mobcapture:release mob_type set from entity @s Item.components."minecraft:custom_data".mob_type

# Check if we have valid mob data
execute unless data storage mobcapture:release mob_type run return fail

# Spawn the mob AT THE ORB'S CURRENT POSITION (not player position)
execute at @s run function mobcapture:release/spawn with storage mobcapture:release

# Remove the orb entity
kill @s
