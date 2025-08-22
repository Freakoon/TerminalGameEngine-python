from world import World
from control import Control
from tile import Tile
from engine import *
from zombie import Zombie
import random


myWorld = World(30,30)
myWorld.create()

player = Entity("👤",myWorld)
player.spawn(0,0)
control = Control(entity=player)

while True:
	os.system("clear")
	myWorld.render()
	player.info()
	control.input = input("Player: ")
	control.render()