# Clear old data
data remove storage mobcapture:release mob_type

# Get mob type from thrown orb
data modify storage mobcapture:release mob_type set from entity @s Item.components."minecraft:custom_data".mob_type

# Exit if no mob data
execute unless data storage mobcapture:release mob_type run return fail

# Spawn the mob
function mobcapture:release/spawn with storage mobcapture:release

# Remove the orb
kill @s
