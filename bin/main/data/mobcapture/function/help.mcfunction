tellraw @s ["",{"text":"═══════════════════════════","color":"gold"}]
tellraw @s ["",{"text":"⚡ MOB CAPTURE GUIDE ⚡","color":"aqua","bold":true}]
tellraw @s ["",{"text":"═══════════════════════════","color":"gold"}]
tellraw @s ["",{"text":"How to Capture:","color":"yellow"}]
tellraw @s ["",{"text":"1. Get a ","color":"gray"},{"text":"Snowball","color":"white"},{"text":" (Capture Ball)","color":"gray"}]
tellraw @s ["",{"text":"2. Weaken the mob (lower health = higher chance)","color":"gray"}]
tellraw @s ["",{"text":"3. Get close (5 blocks) and throw the snowball","color":"gray"}]
tellraw @s ""
tellraw @s ["",{"text":"How to Release:","color":"yellow"}]
tellraw @s ["",{"text":"1. Get the ","color":"gray"},{"text":"Ender Pearl","color":"aqua"},{"text":" with captured mob","color":"gray"}]
tellraw @s ["",{"text":"2. Throw it where you want to release","color":"gray"}]
tellraw @s ""
tellraw @s ["",{"text":"Capturable Mobs:","color":"yellow"}]
tellraw @s ["",{"text":"Passive: ","color":"gray"},{"text":"Pig, Cow, Sheep, Chicken, Rabbit, Horse, Cat, Wolf, Fox, Panda, Bee, Llama","color":"green"}]
tellraw @s ["",{"text":"Hostile: ","color":"gray"},{"text":"Zombie, Skeleton, Creeper, Spider, Enderman, Blaze, Witch","color":"red"}]
tellraw @s ["",{"text":"Other: ","color":"gray"},{"text":"Villager","color":"aqua"}]
tellraw @s ""
tellraw @s ["",{"text":"Your Total Captures: ","color":"yellow"},{"score":{"name":"@s","objective":"mob_captures"},"color":"green"}]
tellraw @s ["",{"text":"═══════════════════════════","color":"gold"}]

scoreboard players reset @s mc.help
scoreboard players enable @s mc.help
