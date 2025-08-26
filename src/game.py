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
player.spawn(8,1)
control = Control(entity=player)

act.clear()

while True:
	myWorld.render()
	player.info(f"PlayerXY: ({player.y+1},{player.x+1})")
	i = input("Player: ")
	control.input = i
	control.render()