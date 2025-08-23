from world import World
from control import Control
from tile import Tile
from engine import *
from action import Action

myWorld = World(30,30)
myWorld.open(file="map.txt",wall="🧱",floor="🟩", drawable="💀️",coin="🕳️")

act = Action("game.log")

player = Entity("👤",myWorld,act)
player.spawn(1,1)
control = Control(entity=player)

act.clear()

time = 1
def trap():
	global time
	player.hp -= 1
	player.system = f"You falled in trap {time} time"
	time += 1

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