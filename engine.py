import os
import datetime
from action import Action
from tile import Tile
from world import World

class Entity:
    def __init__(self, character:str,w:World,action:Action):
        self.hp = 3
        self.entityCharater = character
        
        self.action = action
        self.entityAct = f"({self.entityCharater}) entity"
        
        self.map = w.map
        self.tile = None
        
        self.x = 0
        self.y = 0
        self.oldX = 0
        self.oldY = 0
        #self.map[self.y][self.x] = self.entityCharater

    def moveX(self,x):
        #حرکت ایگرد انتیتی و پاک کردن از مسیر قبل 
        try:
            self.oldX = self.x
            
            time = datetime.datetime.now()
            
           #برسی اینکه تایل بعدی جامد هست یا خیر
            targetTile = self.map[self.y][self.x+x]
            if targetTile.colide == True:
            	self.stopX()
            	self.map[self.y][self.x] = self.entityCharater
            	self.action.save(f"{self.entityAct} colided to wallX.")
            	return "it's wall !"
            
            #کپی از بلاک مقصد و جای‌گذاری به قبل
            if self.tile:
                self.map[self.y][self.x] = self.tile
            self.tile = self.map[self.y][self.x + x]
            
            self.x += x
            #برسی برخورد از چپ
            if self.x < 0:
                self.stopX()
                self.action.save(f"{self.entityAct} colided to left mapX.")
            self.map[self.y][self.x] = self.entityCharater
            	
        #برسی‌ برخورد از راست
        except IndexError:
            self.stopX()
            self.map[self.y][self.x] = self.entityCharater
            self.action.save(f"{self.entityAct} colided to right mapX.")

    def moveY(self,y):
        #حرکت وای و پاک کردن از مسیر قبل
        try:                        
            self.oldY = self.y
            
            #برسی اینکه تایل بعدی جامد هست یا خیر
            targetTile = self.map[self.y+y][self.x]
            if targetTile.colide == True:
            	self.stopY()
            	self.map[self.y][self.x] = self.entityCharater
            	self.action.save(f"{self.entityAct} colided to wallY.")
            	return "it's wall !"
            
            #کپی از مقصد و جای گزاری
            if self.tile:
                self.map[self.y][self.x] = self.tile
            self.tile = self.map[self.y + y][self.x]
            
            self.y += y
            #برسی برخورد از بالا
            if self.y < 0:
                self.stopY()
                self.action.save(f"{self.entityAct} collided to up map.")
            self.map[self.y][self.x] = self.entityCharater
        #برسی برخورد از پایین
        except IndexError:
            self.stopY()
            self.map[self.y][self.x] = self.entityCharater
            self.action.save(f"{self.entityAct} colided to down map.")

    def stopY(self):
        self.y = self.oldY
        self.action.save(f"{self.entityAct} stoped in ({self.x},{self.y})")

    def stopX(self):
        self.x = self.oldX
        self.action.save(f"{self.entityAct} stoped in ({self.x},{self.y})")

    def spawn(self,y,x):
        #انتقال انتیتی به ستون و ردیف مشخص
        if self.tile:
            self.map[self.y][self.x] = self.tile
        self.x = x
        self.y = y
        self.tile = self.map[self.y][self.x]
        self.map[self.y][self.x] = self.entityCharater
        self.action.save(f"{self.entityAct} spawned in ({self.x},{self.y})")

    def clock(self):
        pass

    def info(self):
        print(f"entityHp: {self.hp}")
        print(f"entityX: {self.x+1}")
        print(f"entityY: {self.y+1}")