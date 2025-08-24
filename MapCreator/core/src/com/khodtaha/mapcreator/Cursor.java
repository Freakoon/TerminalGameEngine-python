package com.khodtaha.mapcreator;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.*;

public class Cursor
{
	public float x;
	public float y;
	public float oldX = 400;
	public Rectangle collider;
	
	public boolean is_hold = false;
	public boolean right;
	public boolean left;
	
	private PhoneCamera cam;
	
	public Cursor(PhoneCamera cam)
	{
		this.cam = cam;
		collider = new Rectangle(x,y,5,5);
	}
	
	public void update()
	{
		if(Gdx.input.isTouched())
		{
			x = cam.vector.x;
			y = cam.vector.y;
			collider.setPosition(x,y);
			is_hold = true;
			
			//برسی چپ و راست بودن نشانگر روی صفحه
			if(x < oldX)
			{
				right = false;
				left = true;
			}
			else{
				left = false;
				right = true;
			}
			
		} else {
			collider.setPosition(5000,5000);
			is_hold = false;
			right = false;
			left = false;
		}
	}
	
}
