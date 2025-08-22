import os
from tile import Tile

class World:
	def __init__(self,y,x):
		self.y = y
		self.x = x
		self.tileEmoji = ""
		self.map = []
	def create(self,tileEmoji):
		#تولید جهان با کاشی و ایموجی خاص
		self.tileEmoji = tileEmoji
		for y in range(self.y):
			self.map.append([])
			for x in range(self.x):
				tile_world = Tile(x,y,tileEmoji)
				self.map[y].append(tile_world)
				
	def render(self):
		os.system("clear")
		index = 0
		result = ""
		#بازنویسی کاشی به کاشی جهان و چاپ کردن
		for y in range(self.y):
			for x in self.map[y]:
				index += 1
				try:
					result+=x.texture
				except:
					result+=x
				if index == len(self.map[y]):
					result+="\n"
					break
			index = 0
		print(result)
		