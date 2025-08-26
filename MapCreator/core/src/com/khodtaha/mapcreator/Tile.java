package com.khodtaha.mapcreator;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.graphics.*;
import java.io.*;
import com.badlogic.gdx.math.*;

public class Tile
{
	public int tileSize;
	public float x;
	public float y;
	public boolean is_hollow = false;
	public String color;
	
	public Rectangle collider;
	
	private Color colorObject;
	private ShapeRenderer shape;
	
	public String emoji;
	
	public Tile(ShapeRenderer shape,String name,int tileSize)
	{
		this.shape = shape;
		this.color = name;
		this.tileSize = tileSize;
	}
	
	private Color color(String n)
	{
		if (n.equals("black"))
		{
			emoji = "⬛";
			return colorObject.BLACK;
		}
		else if(n.equals("red"))
		{
			emoji = "🟥";
			return colorObject.RED;
		}
		else if(n.equals("green"))
		{
			emoji = "🟩";
			return colorObject.GREEN;
		}
		else if(n.equals("yellow"))
		{
			emoji = "🟨";
			return colorObject.YELLOW;
		}
		emoji = "🟥";
		return colorObject.WHITE;
	}
	
	public void createCollider()
	{
		collider = new Rectangle(x,y,tileSize,tileSize);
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
