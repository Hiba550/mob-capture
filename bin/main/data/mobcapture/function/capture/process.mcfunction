tag @s add mc.target

execute store result score #mob_health mc.health run data get entity @s Health 1

scoreboard players set #capture_chance mc.chance 75

execute store result score #random mc.random run random value 1..100

execute if score #random mc.random <= #capture_chance mc.chance run function mobcapture:capture/success
execute if score #random mc.random > #capture_chance mc.chance run function mobcapture:capture/fail
