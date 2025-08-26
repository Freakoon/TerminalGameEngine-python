import json
import os

class Action:
	def __init__(self,file):
		self.file = file
	def clear(self):
		if os.path.exists(self.file):
			os.system(f"rm {self.file}")
	def save(self,what):
		with open (self.file,"a") as f:
			f.write(what + "\n")
			