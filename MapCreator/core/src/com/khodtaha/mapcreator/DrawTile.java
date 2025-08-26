package com.khodtaha.mapcreator;

public class DrawTile
{
	private boolean red;
	private boolean green;
	private boolean black;
	private boolean yellow;
	private boolean white;
	
	public DrawTile()
	{
		
	}
	
	public void setColorBoolean(boolean r,boolean g, boolean b, boolean y,boolean w)
	{
		this.red = r;
		this.green = g;
		this.black = b;
		this.yellow = y;
		this.white = w;
	}
	
	public void draw(Tile tile)
	{
		if(red)
		{
			tile.is_hollow = false;
			tile.color = "red";
		}
		else if(yellow)
		{
			tile.is_hollow = false;
			tile.color = "yellow";
		}
		else if(green)
		{
			tile.is_hollow = false;
			tile.color = "green";
		}
		else if(black)
		{
			tile.is_hollow = false;
			tile.color = "black";
		}
		else if(white)
		{
			tile.is_hollow = true;
			tile.color = "black";
		}
	}
}
