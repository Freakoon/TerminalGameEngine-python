import os
from tile import Tile
from world import World

class Entity:
    def __init__(self, character:str,w:World):
        self.hp = 3
        self.entityCharater = character
        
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
            #کپی از بلاک مقصد و جای‌گذاری به قبل
            if self.tile:
                self.map[self.y][self.x] = self.tile
            self.tile = self.map[self.y][self.x + x]
            
            self.oldX = self.x
            self.x += x
            #برسی برخورد از چپ
            if self.x < 0:
                self.stopX()
            self.map[self.y][self.x] = self.entityCharater
        #برسی‌ برخورد از راست
        except IndexError:
            self.stopX()
            self.map[self.y][self.x] = self.entityCharater

    def moveY(self,y):
        try:
            #کپی از مقصد و جای گزاری
            if self.tile:
                self.map[self.y][self.x] = self.tile
            self.tile = self.map[self.y + y][self.x]
            
            self.oldY = self.y
            self.y += y
            #برسی برخورد از بالا
            if self.y < 0:
                self.stopY()
            self.map[self.y][self.x] = self.entityCharater
        #برسی برخورد از پایین
        except IndexError:
            self.stopY()
            self.map[self.y][self.x] = self.entityCharater

    def stopY(self):
        self.y = self.oldY

    def stopX(self):
        self.x = self.oldX

    def spawn(self,y,x):
        #انتقال انتیتی به ستون و ردیف مشخص
        if self.tile:
            self.map[self.y][self.x] = self.tile
        self.x = x
        self.y = y
        self.tile = self.map[self.y][self.x]
        self.map[self.y][self.x] = self.entityCharater

    def clock(self):
        pass

    def info(self):
        print(f"entityHp: {self.hp}")
        print(f"entityX: {self.x+1}")
        print(f"entityY: {self.y+1}")