import sys
from engine import *

class Control:
	def __init__(self,entity:Entity):
		self.entity = entity
		self.lastButton = None
		self.input = ""
	def render(self):
		if self.input == "d":
			self.entity.moveX(1)
			self.lastButton = lambda:self.entity.moveX(1)
			
		elif self.input == "a":
			self.entity.moveX(-1)
			self.lastButton = lambda:self.entity.moveX(-1)
			
		elif self.input == "s":
			self.entity.moveY(1)
			self.lastButton = lambda:self.entity.moveY(1)
			
		elif self.input == "w":
			self.entity.moveY(-1)
			self.lastButton = lambda:self.entity.moveY(-1)
			
		elif self.input == "clock":
			self.entity.clock()
			self.lastButton = lambda:self.entity.clock()
		
		elif self.input == "exit":
			sys.exit()
			
		elif self.input == "":
			if self.lastButton == None:
				pass
			else:
				self.lastButton()