from world import World
from control import Control
from tile import Tile
from engine import *

myWorld = World(30,30)
myWorld.open(file="map.txt",wall="🧱",floor="🟩", drawable="🔮")

player = Entity("👤",myWorld)
player.spawn(0,0)
control = Control(entity=player)

while True:
	myWorld.render()
	player.info()
	control.input = input("Player: ")
	control.render()