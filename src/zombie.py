from engine import Entity
from world import World

class Zombie(Entity):
	def __init__(self,player:Entity,world:World,action):
		super().__init__("🧟",world,action)
		self.x = 16
		self.y = 16
		self.player = player
	def update(self):
		if self.player.x - 1 != self.x or self.player.y - 1 != self.y:
			if self.player.x - 1 > self.x:
				self.moveX(1)
			elif self.player.x - 1 < self.x:
				self.moveX(-1)
			if self.player.y - 1 > self.y:
				self.moveY(1)
			elif self.player.y - 1 < self.y:
				self.moveY(-1)