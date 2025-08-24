package com.khodtaha.mapcreator;
import com.badlogic.gdx.graphics.glutils.*;

public class Grid
{
	private Tile[][] tile;
	private int width;
	private int height;
	private ShapeRenderer shape;
	
	public Grid(int width,int height,ShapeRenderer shape)
	{
		tile = new Tile[height][width];
		this.width = width;
		this.height = height;
		this.shape = shape;
		
	}
	
	public void create(int tileSize)
	{
		for(int y = 0;y<height;y++)
		{
			for (int x = 0;x<width;x++)
			{
				Tile t = new Tile(shape,"",tileSize);
				t.y = y * tileSize;
				t.x = x * tileSize;
				t.createCollider();
				tile[y][x] = t;
			}
		}
	}
	
	
	public void render(int tileSize)
	{
		for(Tile[] row:tile)
		{
			for(Tile t:row)
			{
				t.render(tileSize);
			}
		}
	}
	
	public Tile search(int x , int y)
	{
		return tile[y][x];
	}
	
	public Tile[][] grid()
	{
		return tile;
	}
}
