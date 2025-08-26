package com.khodtaha.mapcreator;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.graphics.g2d.*;
import com.badlogic.gdx.graphics.*;

public class Button
{
	public float x;
	public float y;
	public int scale;
	
	public Color color;
	
	private ShapeRenderer shape;
	private BitmapFont font;
	
	public Rectangle collider;
	
	public String type;
	
	public String text;
	
	public Button(ShapeRenderer shape,int tileSize)
	{
		this.shape = shape;
		this.scale = tileSize;
	}
	
	public Button(BitmapFont font,int scale)
	{
		this.font = font;
		this.scale = scale;
	}
	
	public void create(float x,float y,String text)
	{
		collider = new Rectangle(x,y-45,text.length()*22+11,scale);
		this.text = text;
		this.x = x;
		this.y = y;
	}
	
	public void create(float x,float y,Color color)
	{
		collider = new Rectangle(x,y,scale,scale);
		this.color = color;
		this.x = x;
		this.y = y;
	}
	
	public void foo(ShapeRenderer s)
	{
		s.rect(x,y-45,text.length()*22+11,scale);
	}
	
	public void update(SpriteBatch batch)
	{
		font.draw(batch,text,x,y);
	}
	
	public void update()
	{
		shape.setColor(color);
		shape.rect(x,y,scale,scale);
	}
	
	public boolean checkClick(Cursor cursor)
	{
		if (collider.overlaps(cursor.collider))
		{
			return true;
		} else {
			return false;
		}
	}
}
