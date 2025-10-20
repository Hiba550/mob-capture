# This function is called with execute at @s (at the orb position)
# Spawn the mob 5 blocks in front of the nearest player

# Summon the mob 5 blocks away from the nearest player
$execute as @p at @s run summon $(mob_type) ^ ^ ^5 {Tags:["mc.released"]}

# Visual effects at the spawn location (5 blocks in front of player)
$execute as @p at @s positioned ^ ^ ^5 run particle electric_spark ~ ~1 ~ 0.2 0.2 0.2 0 20 force
$execute as @p at @s positioned ^ ^ ^5 run particle cloud ~ ~1 ~ 0.5 0.5 0.5 0.1 30 force
$execute as @p at @s positioned ^ ^ ^5 run particle happy_villager ~ ~1 ~ 0.3 0.3 0.3 0 10 force
$execute as @p at @s positioned ^ ^ ^5 run particle end_rod ~ ~1 ~ 0.2 0.5 0.2 0.05 15 force

# Sound effects
$execute as @p at @s positioned ^ ^ ^5 run playsound entity.illusioner.mirror_move ambient @a[distance=..10] ~ ~ ~ 1 1
$execute as @p at @s positioned ^ ^ ^5 run playsound entity.player.levelup ambient @a[distance=..10] ~ ~ ~ 0.5 1.5

# Success message
$tellraw @a ["",{"text":"✔ Released ","color":"green"},{"text":"$(mob_type)","color":"yellow"},{"text":"!","color":"green"}]
