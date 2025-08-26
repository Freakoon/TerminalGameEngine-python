import os
from tile import Tile

class World:
    def __init__(self, y, x):
        self.y = y
        self.x = x
        self.tileEmoji = ""
        self.map = []

    def create(self, tileEmoji):
        # تولید جهان با کاشی و ایموجی خاص
        self.tileEmoji = tileEmoji
        self.map = []
        for y in range(self.y):
            self.map.append([])
            for x in range(self.x):
                tile_world = Tile(x, y, tileEmoji)
                self.map[y].append(tile_world)

    def open(self, file, wall, floor, drawable,coin):
        x = 0  
        y = 0  
        m = ""  

        # خواندن فایل
        with open(file, "r", encoding="utf-8") as f:  
            for line in f.readlines():  
                m += line  
                x = len(line.strip("\n"))
                y += 1  

        self.x = x  
        self.y = y  

        # مقداردهی اولیه مپ
        self.map = []
        for yy in range(y):  
            self.map.append([])  
            for xx in range(x):  
                self.map[yy].append("0")  

        # تبدیل مپ و بررسی کاشی‌ها
        yyy = 0  
        for line in m.splitlines():  
            xxx = 0
            for char in line:  
                if char == "🟥":  
                    t = Tile(xxx, yyy, wall)  
                    t.colide = True  
                    t.type = "wall"
                    self.map[yyy][xxx] = t  
                elif char == "🟩":  
                    t = Tile(xxx, yyy, floor)  
                    t.type = "floor"
                    self.map[yyy][xxx] = t  
                elif char == "⬛":  
                    t = Tile(xxx, yyy, drawable)
                    t.type = "drawable" 
                    self.map[yyy][xxx] = t
                else:
                	t = Tile(xxx,yyy,coin)
                	t.type = "coin"
                	t.event = True
                	self.map[yyy][xxx] = t
                xxx += 1  
            yyy += 1  

    def render(self):
        os.system("clear")
        result = ""  
        # بازنویسی کاشی به کاشی جهان و چاپ کردن  
        for y in range(self.y):  
            for tile in self.map[y]:  
                try:  
                    result += tile.texture  
                except:  
                    result += str(tile)  
            result += "\n"
        print(result)