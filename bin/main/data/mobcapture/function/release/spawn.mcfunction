# Spawn mob 5 blocks away from player's facing direction at ground level
$execute as @p at @s anchored feet rotated ~ 0 positioned ^ ^ ^5 run summon $(mob_type) ~ ~1 ~

# Visual and sound effects
particle happy_villager ~ ~1 ~ 0.3 0.3 0.3 0 10 force
particle cloud ~ ~0.5 ~ 0.5 0.5 0.5 0.1 20 force
playsound entity.illusioner.mirror_move ambient @a[distance=..10] ~ ~ ~ 1 1
playsound entity.player.levelup ambient @a[distance=..10] ~ ~ ~ 0.5 1.5

# Success message
$tellraw @a ["",{"text":"✔ Released ","color":"green"},{"text":"$(mob_type)","color":"yellow"},{"text":"!","color":"green"}]
