package com.khodtaha.mapcreator;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.utils.viewport.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.*;

public class PhoneCamera extends OrthographicCamera
{
	public Viewport view;
	public Vector3 vector;
	
	public PhoneCamera(int w,int h)
	{
		super(w,h);
		vector = new Vector3();
		view = new FitViewport(w,h);
		this.setToOrtho(false,w,h);
	}
	
	public void getPoint()
	{
		//تبدیل مختصات تاچ صفحه واقعی به ماتریس دوربین
		vector.set(Gdx.input.getX(),Gdx.input.getY(),0);
		this.unproject(vector);
	}
	
}
