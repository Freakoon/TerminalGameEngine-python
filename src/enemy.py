from engine import Entity
from world import World

class Enemy(Entity):
	def __init__(self,player:Entity,world:World):
		super().__init__("🧟",world)
		self.x = 16
		self.y = 16
		self.player = player
	def run(self):
		#برسی مختصات پلیر با خودش
		if self.player.x - 1 != self.x or self.player.y - 1 != self.y:
			#رفتن طرف پلیر
			if self.player.x - 1 > self.x:
				self.moveX(1)
			elif self.player.x - 1 < self.x:
				self.moveX(-1)
			if self.player.y - 1 > self.y:
				self.moveY(1)
			elif self.player.y - 1 < self.y:
				self.moveY(-1)