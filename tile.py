class Tile:
	def __init__(self,x,y,texture):
		self.id = ""
		self.type = ""
		self.info = {}
		
		self.colide = False
		self.event = False
		
		self.texture = texture
		
		self.x = x
		self.y = y