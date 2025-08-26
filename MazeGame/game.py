from world import World
from control import Control
from engine import *
from action import Action
import sys,os

myWorld = World(0,0)
myWorld.open(file="map.txt",wall="🧱",floor="🟩", drawable="🕷️️",coin="🚪️")

act = Action("game.log")

player = Entity("👤",myWorld,act)
player.spawn(13,2)
control = Control(entity=player)

myWorld.map[1][13].id = "end"

act.clear()

def end():
	if player.tile.id == "end":
		os.system("clear")
		print("Win !")
		sys.exit()

player.func = end

while True:
	myWorld.render()
	player.info(f"PlayerXY: ({player.y+1},{player.x+1})")
	i = input("Player: ")
	control.input = i
	control.render()
	if player.hp == 0:
		os.system("clear")
		print("GameOver")
		break