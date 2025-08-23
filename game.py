from world import World
from control import Control
from tile import Tile
from engine import *
from action import Action
import sys

myWorld = World(30,30)
myWorld.open(file="map.txt",wall="🧱",floor="🟩", drawable="🪨️",coin="🚪️")

act = Action("game.log")

player = Entity("👤",myWorld,act)
player.spawn(3,0)
control = Control(entity=player)

myWorld.map[3][5].id = "exit"

act.clear()

def trap():
	if player.tile.id == "exit":
		sys.exit()
	else:
		player.system = "Door"

player.func = trap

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