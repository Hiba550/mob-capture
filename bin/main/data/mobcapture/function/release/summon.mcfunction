
$summon $(mob_type) ~ ~ ~

particle happy_villager ~ ~1 ~ 0.5 1 0.5 0.1 30 force
playsound entity.enderman.teleport ambient @a[distance=..10] ~ ~ ~ 1 1.2

tellraw @a[tag=mc.releasing] ["",{"text":"✔ Released mob!","color":"green"}]

tp @s ~ -500 ~
kill @s
