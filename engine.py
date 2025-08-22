import os
from tile import Tile
from world import World

class Entity:
	def __init__(self, character:str,w:World):
		self.hp = 3
		self.map = w.map
		self.entityCharater = character
		self.x = 0
		self.y = 0
		self.oldX = 0
		self.oldY = 0
		#self.map[self.y][self.x] = self.entityCharater
	def moveX(self,x):
		#حرکت ایگرد انتیتی و پاک کردن از مسیر قبل 
		try:
			self.map[self.y][self.x] = Tile(self.x,self.y,"🟩")
			self.oldX = self.x
			self.x += x
			#برسی برخورد از چپ
			if self.x < 0:
				self.stopX()
			self.map[self.y][self.x] = self.entityCharater
		#برسی برخورد از راست
		except IndexError:
			self.stopX()
			self.map[self.y][self.x] = self.entityCharater
			
	def moveY(self,y):
		try:
			self.map[self.y][self.x] = Tile(self.x,self.y,"🟩")
			self.oldY = self.y
			self.y += y
			if self.y < 0:
				self.stopY()
			self.map[self.y][self.x] = self.entityCharater
		except IndexError:
			self.stopY()
			self.map[self.y][self.x] = self.entityCharater
			
	def stopY(self):
		self.y = self.oldY
		
	def stopX(self):
		self.x = self.oldX
		
	def spawn(self,y,x):
		self.map[self.y][self.x] = Tile(self.x,self.y,"🟩")
		self.x = x
		self.y = y
		self.map[self.y][self.x] = self.entityCharater
		
	def clock(self):
		pass
		
	def info(self):
		print("entityHp==",self.hp)
		print("entityX==",self.x)
		print("entityY==",self.y)
		