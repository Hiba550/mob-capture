# Main tick function - runs every tick

# Find mob capture orb entities and check for nearby mobs
execute as @e[type=mobcapture:mob_capture_orb] at @s run function mobcapture:capture/check_snowball

# Find mob release orb entities that were thrown and release the mob
execute as @e[type=mobcapture:mob_release_orb] at @s run function mobcapture:release/prepare

# Enable help trigger for all players
scoreboard players enable @a mc.help
execute as @a[scores={mc.help=1..}] run function mobcapture:help
