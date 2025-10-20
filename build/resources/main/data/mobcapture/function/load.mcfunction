scoreboard objectives add mob_captures dummy "§b⚡ Mob Captures"
scoreboard objectives add mc.health dummy
scoreboard objectives add mc.random dummy
scoreboard objectives add mc.chance dummy
scoreboard objectives add mc.const dummy

scoreboard players set #100 mc.const 100
scoreboard players set #20 mc.const 20
scoreboard players set #3 mc.const 3
scoreboard players set #2 mc.const 2

tellraw @a ["",{"text":"⚡ Mob Capture Datapack Loaded!","color":"aqua","bold":true},"\n",{"text":"Craft Mob Capture Orbs to start capturing mobs!","color":"gray"}]
tellraw @a ["",{"text":"Type ","color":"gray"},{"text":"!help","color":"white","clickEvent":{"action":"run_command","value":"/trigger mc.help"}},{"text":" for instructions","color":"gray"}]

scoreboard objectives add mc.help trigger
