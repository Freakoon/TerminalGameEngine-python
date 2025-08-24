package com.khodtaha.mapcreator;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.graphics.*;
import java.io.*;

public class Tile
{
	public float x;
	public float y;
	public boolean is_hollow = false;
	
	private Color colorObject;
	public String color;
	private ShapeRenderer shape;
	
	public Tile(ShapeRenderer shape,String name)
	{
		this.shape = shape;
		this.color = name;
	}
	
	private Color color(String n)
	{
		if (n.equals("black"))
		{
			return colorObject.BLACK;
		}
		else if(n.equals("red"))
		{
			return colorObject.RED;
		}
		else if(n.equals("green"))
		{
			return colorObject.GREEN;
		}
		else if(n.equals("yellow"))
		{
			return colorObject.YELLOW;
		}
		return colorObject.WHITE;
	}
	
	public void render(int tileSize)
	{
		if (is_hollow)
		{
			shape.setColor(color(""));
			shape.rect(x,y,tileSize,tileSize);
		} 
		else
		{
			shape.setColor(color(color));
			shape.rect(x,y,tileSize,tileSize);
		}
	}
}
