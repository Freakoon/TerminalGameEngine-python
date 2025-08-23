class Tile:
	def __init__(self,x,y,texture):
		self.info = {}
		self.colide = False
		self.type = ""
		self.event = False
		
		self.texture = texture
		
		self.x = x
		self.y = y