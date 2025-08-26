package com.khodtaha.mapcreator;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.graphics.*;

public class ColorButtons
{
	private float x;
	private float y;
	private int yPlus = 60;
	
	public Button[] buttons;
	
	public ColorButtons(float x, float y)
	{
		this.x = x;
		this.y = y;
	}
	
	public void create(int tileSize,ShapeRenderer shape)
	{
		Color[] color = {Color.RED,Color.GREEN,Color.BLACK,Color.YELLOW};
		String[] types = {"red","green","black","yellow"};
		buttons = new Button[color.length];
		for (int index = 0;index<color.length;index++)
		{
			Button b = new Button(shape,tileSize);
			b.create(x,y+(index*yPlus),color[index]);
			b.type = types[index];
			buttons[index] = b;
		}
	}
	
	public Button search(int x)
	{
		return buttons[x];
	}
	
	public void render()
	{
		for(Button button:buttons)
		{
			button.update();
		}
	}
}
