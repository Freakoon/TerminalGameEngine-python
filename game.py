from world import World
from control import Control
from tile import Tile
from engine import *
from action import Action

myWorld = World(30,30)
myWorld.open(file="map.txt",wall="🧱",floor="🟩", drawable="🔮")

act = Action("game.log")

player = Entity("👤",myWorld,act)
player.spawn(4,0)
control = Control(entity=player)

act.clear()

while True:
	myWorld.render()
	player.info()
	control.input = input("Player: ")
	control.render()