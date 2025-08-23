package com.khodtaha.mapcreator;
import com.badlogic.gdx.*;
import com.badlogic.gdx.graphics.*;
import com.badlogic.gdx.utils.viewport.*;
import com.badlogic.gdx.graphics.glutils.*;
import com.badlogic.gdx.math.*;
import com.badlogic.gdx.graphics.g2d.*;

public class MainScreen implements Screen
{
	final int width = 800;
	final int height = 400;
	
	PhoneCamera camera;
	
	BitmapFont font;
	SpriteBatch batch;
	ShapeRenderer shape;
	
	boolean is_hold = false;
	float pointX = 0;
	float pointY = 0;
	Rectangle point;
	
	Rectangle add;
	Rectangle del;
	Rectangle create;
	
	Preferences perf;
	
	int mapX;
	int mapY;
	
	MyGdxGame game;
	public MainScreen(MyGdxGame g)
	{
		game = g;
	}

	@Override
	public void render(float p1)
	{
		camera.update();
		shape.setProjectionMatrix(camera.combined);
		batch.setProjectionMatrix(camera.combined);
		Gdx.gl.glClearColor(0,0,0,1);
		Gdx.gl.glClear(Gdx.gl.GL_COLOR_BUFFER_BIT);
		camera.getPoint();
		
		if (Gdx.input.isTouched())
		{
			pointX = camera.vector.x;
			pointY = camera.vector.y;
			is_hold = true;
			
		} else {
			is_hold = false;
		}
		
		if (is_hold)
		{
			point.setPosition(pointX,pointY);
			
			if (point.overlaps(add))
			{
				try
				{
					mapX ++;
					mapY ++;
					Thread.sleep(200);
				}
				catch(InterruptedException e)
				{
					e.printStackTrace();
				}
			}
			
			else if (point.overlaps(del))
			{
				try
				{
					mapX --;
					mapY --;
					Thread.sleep(200);
				}
				catch(InterruptedException e)
				{
					e.printStackTrace();
				}
			}
			
			else if (point.overlaps(create))
			{
				perf.putInteger("x",mapX);
				perf.putInteger("y",mapY);
				perf.flush();
				game.setScreen(new EditScreen(game));
			}
		}
		
		batch.begin();
		font.draw(batch,pointX + " , " + pointY,350,50);
		font.draw(batch,"Add",65,350);
		font.draw(batch,"Del",680,350);
		font.draw(batch,"Width:" + mapX,50,185);
		font.draw(batch,"Height:" + mapY,670,185);
		font.draw(batch,"Create",370,226);
		batch.end();
	}

	@Override
	public void resize(int p1, int p2)
	{
		camera.view.update(p1,p2);
	}

	@Override
	public void show()
	{
		//تبدیل صفحه نمایش به مختصات ثابت 800 در 400
		camera = new PhoneCamera(800,400);
		
		shape = new ShapeRenderer();
		batch = new SpriteBatch();
		
		point = new Rectangle(0,0,5,5);
		
		add = new Rectangle(48,320,50,50);
		del = new Rectangle(678,320,50,50);
		create = new Rectangle(370,226,50,50);
		
		font = new BitmapFont();
		font.setScale(2);
	}

	@Override
	public void hide()
	{
		
	}

	@Override
	public void pause()
	{
		
	}

	@Override
	public void resume()
	{
		
	}

	@Override
	public void dispose()
	{
		//آزاد کردن منابع
		shape.dispose();
		batch.dispose();
		font.dispose();
	}

	
}
